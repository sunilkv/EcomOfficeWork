import express, { type ErrorRequestHandler } from 'express'
import { z } from 'zod'
import { Catalogue } from './catalogue.js'

export type SalesMailer = (mail: {
  replyTo: string
  subject: string
  text: string
}) => Promise<void>
const form = z.strictObject({
  productId: z.number().int().positive(),
  name: z
    .string()
    .trim()
    .min(2)
    .max(100)
    .regex(/^[^\r\n]+$/),
  email: z.email().max(254),
  phone: z
    .string()
    .max(30)
    .refine((s) => /^\+?\d{7,15}$/.test(s.replace(/[ ().-]/g, '')))
    .optional(),
  message: z.string().max(1000).optional(),
})
const failure = (code: string, message: string) => ({
  error: { code, message },
})
export function createApp(c: Catalogue, send: SalesMailer) {
  const app = express()
  app.disable('x-powered-by')
  app.use(express.json({ limit: '12kb' }))
  app.get('/health', (_, res) => {
    res.json({ status: 'ok' })
  })
  app.get('/api/home', (_, res) => {
    res.json(c.home)
  })
  app.get('/api/categories/:id/products', (req, res, next) => {
    const result = c.category(req.params.id)
    if (result) res.json(result)
    else next()
  })
  app.get('/api/products/search', (req, res) => {
    const q = z.string().trim().min(1).max(200).safeParse(req.query.q)
    if (!q.success)
      res.status(400).json(failure('INVALID_INPUT', 'Enter 1–200 characters.'))
    else res.json({ products: c.search(q.data) })
  })
  app.get('/api/products/:id', (req, res, next) => {
    const p = c.find(Number(req.params.id))
    if (p) res.json(p)
    else next()
  })
  app.get('/api/products/:id/image', async (req, res, next) => {
    const p = c.find(Number(req.params.id))
    if (!p) return next()
    const data = await c.source.image(p.id)
    res
      .type(data[0] === 255 ? 'jpeg' : data[0] === 137 ? 'png' : 'webp')
      .send(data)
  })
  app.post('/api/enquiries', async (req, res, next) => {
    const parsed = form.safeParse(req.body)
    if (!parsed.success) {
      res
        .status(400)
        .json(failure('INVALID_INPUT', 'Check your contact details.'))
      return
    }
    const { name, email, phone, message, productId } = parsed.data
    const p = c.find(productId)
    if (!p) return next()
    try {
      await send({
        replyTo: email,
        subject: `Enquiry #${p.id} — ${p.title}`,
        text: [
          p.title,
          `ID ${p.id} • USD ${p.price}`,
          name,
          email,
          phone,
          message,
        ]
          .filter(Boolean)
          .join('\n'),
      })
      res.json({ status: 'accepted' })
    } catch {
      res
        .status(502)
        .json(failure('MAIL_ERROR', 'Delivery could not be confirmed.'))
    }
  })
  app.use((_, res) => {
    res.status(404).json(failure('NOT_FOUND', 'Item unavailable.'))
  })
  const errors: ErrorRequestHandler = (err, _req, res, _next) => {
    if (err.status === 400 || err.status === 413)
      res.status(err.status).json(failure('INVALID_INPUT', 'Invalid body.'))
    else res.status(500).json(failure('INTERNAL', 'Service unavailable.'))
  }
  app.use(errors)
  return app
}
