import test from 'node:test'
import assert from 'node:assert/strict'
import request from 'supertest'
import { createApp } from './app.js'
import { Catalogue, snapshot } from './catalogue.js'
import { source } from './source.js'

const ids = [8, 12, 1, 3, 7]
const c = new Catalogue(snapshot, ids)
const api = request(createApp(c, async () => {}))
const fields = { name: 'Sam Test', email: 'sam@example.com', productId: 12 }

test('home preserves curation and rejects duplicates', async () => {
  const res = await api.get('/api/home').expect(200)
  assert.deepEqual(
    res.body.featured.map((p: { id: number }) => p.id),
    ids,
  )
  assert.throws(() => new Catalogue(snapshot, [1, 1, 2, 3, 4]))
})
test('category partitions match rating order and membership', async () => {
  const { body } = await api.get('/api/categories/beauty/products').expect(200)
  assert.equal(body.topRated.length, 2)
  const expected = snapshot
    .list()
    .filter((p) => p.category === 'beauty')
    .sort((a, b) => b.rating.rate - a.rating.rate)
  assert.deepEqual([...body.topRated, ...body.additional], expected)
})
test('trimmed case insensitive search and empty results', async () => {
  const { body } = await api
    .get('/api/products/search')
    .query({ q: '  SOFa ' })
    .expect(200)
  assert.ok(body.products.length)
  assert.deepEqual(
    body.products,
    snapshot.list().filter((p) => /sofa/i.test(p.title + ' ' + p.description)),
  )
  await api.get('/api/products/search?q=ZZZ123').expect(200, { products: [] })
  await api.get('/api/products/search?q=%20').expect(400)
})
test('details and image come from backend', async () => {
  const { body } = await api.get('/api/products/12').expect(200)
  assert.equal(body.id, 12)
  await api.get(body.imageUrl).expect('content-type', /image/).expect(200)
  await api.get('/api/products/999').expect(404)
})
test('invalid data never mails and valid enquiry uses real title', async () => {
  const sent: string[] = []
  const client = request(
    createApp(c, async (m) => {
      sent.push(m.text)
    }),
  )
  for (const bad of [{ email: 'bad' }, { phone: 'abc' }, { title: 'fake' }])
    await client
      .post('/api/enquiries')
      .send({ ...fields, ...bad })
      .expect(400)
  await client
    .post('/api/enquiries')
    .send({ ...fields, productId: 999 })
    .expect(404)
  assert.equal(sent.length, 0)
  await client
    .post('/api/enquiries')
    .send(fields)
    .expect(200, { status: 'accepted' })
  assert.ok(sent[0].includes(c.find(12)!.title))
  assert.ok(sent[0].includes(fields.email))
})
test('SMTP failure never acknowledged', async () => {
  await request(
    createApp(c, async () => {
      throw Error()
    }),
  )
    .post('/api/enquiries')
    .send(fields)
    .expect(502)
})
test('blocked upstream and invalid responses use snapshot', async () => {
  assert.equal(
    await source(false, async () => new Response('', { status: 403 })),
    snapshot,
  )
  assert.equal(await source(false, async () => Response.json([])), snapshot)
})
test('healthy upstream translated and image routed locally', async () => {
  const items = snapshot
    .list()
    .map((p) => ({ ...p, image: 'https://fakestoreapi.com/img/item+demo.png' }))
  const live = await source(false, async () => Response.json(items))
  assert.notEqual(live, snapshot)
  assert.equal(live.list()[0].imageUrl, '/api/products/1/image')
})
