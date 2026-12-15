import { z } from 'zod'
import { snapshot, type ProductSource } from './catalogue.js'

const item = z.object({
  id: z.number().int().positive(),
  title: z.string(),
  description: z.string(),
  price: z.number().nonnegative(),
  category: z.string().min(1),
  rating: z.object({ rate: z.number(), count: z.number().int() }),
  image: z.string().regex(/^https:\/\/fakestoreapi\.com\/img\/[\w.+%-]+$/),
})

// Load one consistent catalogue per process. Never swap products during an enquiry.
export async function source(
  offline: boolean,
  get = fetch,
): Promise<ProductSource> {
  if (offline) return snapshot
  try {
    const res = await get('https://fakestoreapi.com/products', {
      signal: AbortSignal.timeout(4500),
      redirect: 'error',
    })
    if (!res.ok) throw Error()
    const items = z
      .array(item)
      .min(5)
      .parse(await res.json())
    if (new Set(items.map((p) => p.id)).size !== items.length) throw Error()
    const products = items.map(({ image, ...p }) => ({
      ...p,
      imageUrl: '/api/products/' + p.id + '/image',
    }))
    return {
      list: () => products,
      async image(id) {
        const p = items.find((p) => p.id === id)
        if (!p) throw Error()
        const r = await get(p.image, {
          redirect: 'error',
          signal: AbortSignal.timeout(6000),
        })
        if (
          !r.ok ||
          !r.body ||
          !/^image\/(png|jpeg|webp)/.test(r.headers.get('content-type') ?? '')
        )
          throw Error()
        const chunks: Uint8Array[] = []
        let size = 0
        for await (const chunk of r.body as unknown as AsyncIterable<Uint8Array>) {
          size += chunk.length
          if (size > 5000000) throw Error()
          chunks.push(chunk)
        }
        return Buffer.concat(chunks)
      },
    }
  } catch {
    console.warn(
      'Fake Store unavailable. Using bundled DummyJSON demo products.',
    )
    return snapshot
  }
}
