# System architecture

One Android app, one modular Node.js service and a local sales inbox. The arrows below show runtime calls.

```mermaid
flowchart TD
    UI[Compose screens] -->|actions| VM[Screen ViewModels]
    VM -->|StateFlow| UI
    VM --> D[Domain use cases and repository contracts]
    D -->|runtime dispatch| R[Repository implementations]
    R --> H[Retrofit and OkHttp]
    H --> API[Express routes]
    UI -->|backend image paths via Coil| API
    API --> C[Catalogue]
    API --> E[Enquiry handler]
    C --> P[ProductSource]
    E --> P
    P --> F[Fake Store adapter]
    E --> M[SalesMailer]
    M --> N[Nodemailer SMTP]
    N --> I[Mailpit sales inbox]
```

## Android Clean Architecture with MVVM

Compile-time dependencies run inward. Both presentation and data depend on domain. Domain is pure Kotlin and knows nothing about Android, Retrofit, DTOs or Compose. Only the app composition root wires concrete implementations through constructors.

```text
android/app/src/main/java/.../
  MainActivity.kt    NavHost and route-scoped ViewModel factories
  presentation/      Screens.kt and State.kt
  domain/            Models.kt
  data/              Network.kt and AppContainer
```

- Each route collects immutable StateFlow using collectAsStateWithLifecycle. Stateless screens take state and callbacks. Home opens category, search or details. Details opens enquiry. Success is a state of enquiry. Continue browsing pops to home.
- ReadModel is scoped per navigation entry. Search uses a new destination per submission. EnquiryModel handles validation, submission and confirmation.
- Navigation arguments carry IDs and search terms. rememberSaveable retains the search draft. Contact data stays in memory and can be lost on process death.
- Store implements CatalogueRepository and EnquiryRepository. SubmitEnquiry coordinates validation. DTOs map to domain products. Read failures show retry, submission failures retain the draft. Only debug permits emulator HTTP.

## Node.js and TypeScript

- server.ts wires environment settings, source selection and SMTP.
- app.ts handles HTTP, validation, enquiry coordination and error responses.
- catalogue.ts owns ranking, filtering, curation and the bundled source.
- source.ts translates Fake Store data and fetches image bytes from allowed HTTPS paths with a timeout and a size limit.

## Enquiry sequence and failure handling

1. A tap moves the form from editing to submitting after local validation. Ignore taps while submitting. Rotation only re-renders state.
2. Express validates input and rejects invalid data before sending mail. EnquiryService resolves the product by ID and composes a plain-text message with authoritative details. Configure sender and recipient server-side. Use the validated customer email for Reply-To.
3. SalesMailer awaits SMTP acceptance for the configured recipient. Only a positive response allows HTTP 200 and the thank-you state.
4. On rejection, keep the draft and allow explicit retry. On timeout after sending, delivery is uncertain. Explain that uncertainty and avoid automatic POST retries. The tap guard cannot guarantee exactly-once delivery.
