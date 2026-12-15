import products from '../catalogue/products.json' with { type: 'json' }
import { readFile } from 'node:fs/promises'

export type Product = (typeof products)[number]
export interface ProductSource {
  list(): Product[]
  image(id: number): Promise<Buffer>
}
export const snapshot: ProductSource = {
  list: () => products,
  image: (id) => readFile(new URL(`../catalogue/${id}.webp`, import.meta.url)),
}

export class Catalogue {
  readonly home
  constructor(
    readonly source: ProductSource,
    ids: number[],
  ) {
    const featured = ids.map((id) => this.find(id))
    if (
      ids.length !== 5 ||
      new Set(ids).size !== 5 ||
      featured.includes(undefined)
    )
      throw Error('Choose five distinct existing FEATURED_IDS')
    const categories = [...new Set(source.list().map((p) => p.category))].map(
      (id) => ({ id, name: id[0].toUpperCase() + id.slice(1) }),
    )
    this.home = { featured, categories }
  }
  find(id: number) {
    return this.source.list().find((p) => p.id === id)
  }
  search(term: string) {
    return this.source
      .list()
      .filter((p) =>
        [p.title, p.description].some((s) =>
          s.toLowerCase().includes(term.toLowerCase()),
        ),
      )
  }
  category(id: string) {
    const category = this.home.categories.find((c) => c.id === id)
    if (!category) return
    const items = this.source
      .list()
      .filter((p) => p.category === id)
      .sort(
        (a, b) =>
          b.rating.rate - a.rating.rate ||
          b.rating.count - a.rating.count ||
          a.id - b.id,
      )
    const cut = Math.min(2, Math.max(1, items.length - 1))
    return {
      category,
      topRated: items.slice(0, cut),
      additional: items.slice(cut),
    }
  }
}
