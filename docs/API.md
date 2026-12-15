# HTTP contract

Debug emulator base URL is http://10.0.2.2:3000/. JSON unless specified. Encode category IDs as single URL segments and searches as query parameters. A category ID is an opaque string issued by the backend.

| Method and path | Successful response (200) |
|---|---|
| GET /api/home | {featured: Product[], categories: Category[]} |
| GET /api/categories/{id}/products | {category: Category, topRated: Product[], additional: Product[]} |
| GET /api/products/search?q=shirt | {products: Product[]} |
| GET /api/products/{id} | Product |
| GET /api/products/{id}/image | Image bytes with correct image content type |
| POST /api/enquiries | {"status":"accepted"} after SMTP acceptance |
| GET /health | {"status":"ok"} for process readiness |

One home response reduces startup requests and keeps categories and selections consistent. The trade-off is that both sections share a failure state. Register search before the parameterized product route.

## Example home response fragment

One example product is shown. A successful home response must contain exactly five distinct products.

```json
{
  "featured": [{
    "id": 1, "title": "Backpack", "description": "Everyday backpack",
    "price": 109.95, "category": "Accessories",
    "imageUrl": "/api/products/1/image", "rating": {"rate": 4.5, "count": 120}
  }],
  "categories": [{"id": "accessories", "name": "Accessories"}]
}
```

## Example enquiry body

```json
{"productId":1,"name":"Sam Lee","email":"sam@example.com","message":"Is this available?"}
```

Phone and message are optional strings. IDs for products are positive integers. See [validation rules](../DECISIONS.md).

## Failure contract

```json
{"error":{"code":"INVALID_INPUT","message":"Check the highlighted fields."}}
```

Use 400 for invalid fields, 413 for oversized bodies, 404 for unknown IDs, 502 for unconfirmed SMTP and 500 for unexpected failures. A valid search with no matches returns 200 and an empty list.
