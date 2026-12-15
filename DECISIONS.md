# Design decisions and assumptions

These choices fill gaps in the acceptance criteria. No required feature has been intentionally dropped at design time. See the implementation notes below for changes.

## Business rules

- Home uses five unique backend-configured IDs in business order. Validate count and uniqueness on startup. If an ID disappears, fail startup so the configuration can be corrected. Silently substituting products would override the owner's choice.
- Categories come from the provider. Sort by rating descending, then review count descending, then ID ascending. For n ≥ 2 feature min(2, n − 1) items and show the rest once. For one item feature it alone. For zero show an empty state.
- Search all titles and descriptions by trimmed, case-insensitive literal substring on explicit submission. Reject blank queries. The catalogue is small enough for in-memory filtering without pagination.
- Assume USD and display localized currency. Guests supply trimmed name (2–100 characters), valid email, optional phone (7–15 digits after removing common punctuation) and optional message (up to 1,000 characters). Validate in both layers. No customer email is required.
- The local sales inbox is Mailpit. It captures SMTP mail for review and cannot prove external delivery. Keep the sales recipient in server configuration. No application database or permanent lead history. Use synthetic contacts for testing and clear captured mail after review.

## Scope and evolution

Fake Store is an allowed starting point. A product adapter translates provider data to our own models. A mail adapter isolates Nodemailer. Compose theme tokens and reusable product cards isolate visual changes. One Android module and one Node process keep setup small. Package boundaries rely on review until separate modules are warranted.

Guest browsing and enquiries need no login, admin UI, checkout, payments, offline sync, recommendations or in-app AI. Live data requires connectivity. The image proxy adds bandwidth but keeps all product requests on our backend.

## With another day

Prioritise durable enquiry deduplication and abuse controls before live email. Add automated emulator coverage against seeded fixtures, measure cold setup, then test accessibility and improve catalogue caching. Record any real omissions and their reasons after implementation.

## Implementation choices

- At startup the backend attempts Fake Store once. On network, status or schema failure it loads 20 bundled [DummyJSON](https://dummyjson.com/products?limit=30) products and thumbnails (first 20 at capture, review count from the sample reviews). This is independent demo data. IDs can denote different products across restarts. Restart the app with the server when switching sources. Keep production catalogues on stable IDs. For a reproducible demo choose OFFLINE=true. Verify third-party asset rights before commercial use.
- The live list is kept until restart. Failed images show a placeholder. The server does not silently substitute an unrelated demo image. Live access returned 403 during review.
- Each navigation entry gets a ReadModel for read-only requests. EnquiryModel owns the draft and submission state. This reduces duplicated loading logic while keeping separate screen lifetimes. Retrofit uses Gson. Node tests use the built-in runner and Supertest.
- The Express handler coordinates the short enquiry operation with an injected mail function. Extract a dedicated service when delivery gains retries or a queue. No persistent deduplication or external delivery guarantee. Debug HTTP is for emulator testing only.
- No acceptance criterion was intentionally removed. Automated UI tests and visual verification are outstanding. Prioritise an emulator walkthrough and clean setup timing before submission.
