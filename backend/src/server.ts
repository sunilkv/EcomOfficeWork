import { source } from './source.js'
import 'dotenv/config'
import nodemailer from 'nodemailer'
import { createApp } from './app.js'
import { Catalogue } from './catalogue.js'

const env = process.env
const catalogue = new Catalogue(
  await source(env.OFFLINE === 'true'),
  (env.FEATURED_IDS ?? '12,8,2,16,14').split(',').map(Number),
)
const transport = nodemailer.createTransport({
  host: env.SMTP_HOST ?? '127.0.0.1',
  port: Number(env.SMTP_PORT ?? 1025),
  connectionTimeout: 3000,
  greetingTimeout: 3000,
  socketTimeout: 5000,
})
createApp(catalogue, async (mail) => {
  const result = await transport.sendMail({
    ...mail,
    from: 'catalogue@example.com',
    to: env.SALES_EMAIL ?? 'sales@example.com',
  })
  if (!result.accepted.length) throw Error('Rejected')
}).listen(3000, env.BIND_HOST ?? '0.0.0.0')
