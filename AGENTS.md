# AGENTS.md

## 1. Project Overview

OfficeWorks Product Catalogue is a native Android application with a Node.js backend.
Guests browse featured products, explore categories, search, view product details and submit enquiries to sales.

## 2. Developer Role

Act as a senior Android and backend engineer. Understand the requirements first.
Follow Clean Architecture and SOLID principles. Prioritize simplicity and maintainability.
Avoid unnecessary abstractions. Explain significant technical decisions, consider edge cases
and failure scenarios, and review and verify generated code to production standards.

## 3. Mandatory Development Workflow

1. Read relevant requirements.
2. Inspect the existing implementation.
3. Identify affected files.
4. Explain the proposed solution.
5. Provide an implementation plan.
6. Show the proposed code diff.
7. Wait for explicit user approval.
8. Apply only approved changes.
9. Build and run relevant tests.
10. Report changes and verification results.

Do not skip review or approval.

## 4. Code Change Approval

- Never modify files without explicit user approval.
- Show proposed changes as a diff before applying them.
- Explain the purpose of each change.
- Wait for user approval before editing files.
- Allow the user to request revisions or reject changes.
- Read-only inspection is allowed without approval.
- Use a complete unified diff and list files being created, modified or deleted.
- Obtain fresh approval for additional changes.
- Preserve unrelated user modifications. Avoid project-wide automatic formatting.
- Never commit, push or deploy without explicit permission.

After approval, routine build and test commands may generate temporary build outputs.

## 5. Source of Truth

Read the following documents when available.

- docs/REQUIREMENTS.md
- docs/ARCHITECTURE.md
- docs/API.md
- DECISIONS.md
- README.md
- AI_USAGE.md

Follow agreed requirements. Identify ambiguities, explain their impact, recommend a
solution and seek clarification for material decisions. Record accepted assumptions
in DECISIONS.md. Do not introduce additional features without approval.

## 6. Functional Requirements

### FR-01 Home Screen

Display exactly five business-selected products in configured order. Display available
categories and support product selection and search.

### FR-02 Category Screen

Show only products in the selected category. Separate top-rated and remaining products
without duplication. Handle categories with few or no products.

### FR-03 Search

Search on request using documented matching rules. Handle case and whitespace
differences. Show only matches and provide a useful empty state.

### FR-04 Product Details

Display image, title, description, price, category, rating, review count and Enquire
action. Back navigation must restore the previous screen.

### FR-05 Product Enquiry

Collect and validate contact information. Associate the enquiry with the selected
product and email the configured sales address. Confirm success only after SMTP
acceptance. Prevent duplicate submissions. Preserve input on failure, display a
meaningful error and allow retry.

## 7. Technology Stack

- Android uses Kotlin, Jetpack Compose, Material 3, MVVM, Clean Architecture, Hilt,
  Retrofit, Kotlin Coroutines, StateFlow, Navigation Compose, Coil, JUnit and Kotlin Coroutines Test.
- Backend uses Node.js, TypeScript, Express, Zod, Nodemailer and dotenv.
- Infrastructure uses Docker, Docker Compose, Mailpit and AWS-compatible configuration.

Prefer existing dependencies. Explain and obtain approval before adding dependencies
or changing versions.

## 8. Project Structure

Maintain this logical structure while respecting existing file locations.

~~~text
product-catalogue/
  android/app/src/main/java/com/officework/ecom/
    config/
    data/
      remote/
      dto/
      mapper/
      repository/
    domain/
      model/
      repository/
      usecase/
    presentation/
      screens/
      components/
      viewmodel/
      theme/
      Routes.kt
    di/
    MainActivity.kt
  backend/src/
  docs/
  compose.yaml
  .env.example
  AGENTS.md
  AI_USAGE.md
  DECISIONS.md
  README.md
~~~

## 9. Android Architecture Rules

### Presentation Layer

Use small reusable Compose components for rendering, interaction and errors.
Use ViewModels for screen state and unidirectional data flow. Pass state down and
events up. Keep business logic and direct API calls out of composables.
Collect StateFlow using collectAsStateWithLifecycle(). Centralize navigation in Routes.kt.

### Domain Layer

Keep models, validation, repository interfaces and use cases independent of Android UI,
Retrofit and API DTOs. Prefer immutable models, focused single-responsibility use cases
and meaningful business terminology.

### Data Layer

Use Retrofit for HTTP. Handle unsuccessful responses, map DTOs to domain models and
implement domain repository interfaces. Keep API details and DTOs out of the UI.

### Dependency Direction

Presentation and data depend on domain. Use Hilt to bind repository interfaces to implementations.

## 10. Kotlin Coding Standards

- Follow Kotlin conventions. Prefer val, immutable collections and meaningful names.
- Avoid unnecessary nullable types and non-null assertions (!!).
- Use data classes for immutable state and sealed types for finite UI states.
- Prefer constructor injection.
- Avoid GlobalScope and main-thread blocking. Use suspend functions for asynchronous
  operations and viewModelScope for ViewModel coroutines.
- Propagate CancellationException. Avoid empty catch blocks.
- Avoid duplicated business logic and redundant comments. Explain complex decisions.

## 11. UI and UX Guidelines

- Follow Material 3 with consistent spacing, typography, centralized colors and themes.
- Support different screen sizes, system bars, keyboard insets, accessibility and large fonts.
- Provide meaningful content descriptions. Avoid hardcoded user-facing strings where practical.
- Display image placeholders and loading indicators. Prevent repeated submissions and
  preserve user input during recoverable failures.
- Consider loading, success, empty, error and retry states for each data-driven screen.

## 12. State Management

Expose immutable StateFlow from ViewModels.

~~~kotlin
private val _state = MutableStateFlow(UiState())
val state: StateFlow<UiState> = _state.asStateFlow()
~~~

User actions reach the ViewModel, which invokes use cases backed by repositories.
Results update StateFlow and Compose renders the new state. Avoid duplicate sources
of truth. Keep transitions predictable and testable.

## 13. Navigation Rules

Use Navigation Compose with these routes.

- home
- category/{category}
- search/{query}
- product/{id}
- enquire/{id}

Pass identifiers instead of complete product objects. Retrieve arguments using
SavedStateHandle. Encode dynamic arguments appropriately. Preserve expected back-stack
behavior, avoid duplicate destinations and use callbacks to keep screens independent of NavController.

## 14. Backend Architecture Rules

- Use strict TypeScript. Separate HTTP handling from business logic and isolate product providers.
- Validate incoming requests and external responses. Return meaningful HTTP status codes
  and consistent error structures.
- Handle external failures and configure network timeouts.
- Keep SMTP configuration on the backend and services stateless where practical.
- Route all product data, including images, through the backend. Android must never
  contact the external product API directly.

## 15. API Contract

~~~text
GET  /health
GET  /api/home
GET  /api/categories/{id}/products
GET  /api/products/search?q={query}
GET  /api/products/{id}
GET  /api/products/{id}/image
POST /api/enquiries
~~~

Document requests and responses in docs/API.md. Never silently change contracts.
Explain breaking changes before implementation. Update affected Android models and
keep documentation synchronized.

## 16. Security Guidelines

- Never hardcode credentials or commit secret-bearing .env files. Use environment
  variables and safe placeholders in .env.example.
- Validate external input and verify product IDs before processing enquiries.
- Prevent email header injection. Avoid logging customer contact information.
- Never expose SMTP credentials to Android or internal exceptions to users.
- Use HTTPS in production. Restrict cleartext communication to local development.
- Avoid unrestricted external image fetching.

## 17. Error Handling

Consider offline operation, timeouts, malformed API responses, server errors, missing
products, empty results and SMTP failure. Provide useful user-facing messages and
retry for recoverable failures. Preserve form data on failure. Never report false
success. Guard against crashes from unexpected responses and unlimited automatic retries.

## 18. Testing Requirements

Write tests alongside implementation.

### Android Unit Tests

Cover ViewModel transitions, input validation, submission success, duplicate prevention,
draft preservation on failure, loading failure and retry, repository mapping and use cases.
Use JUnit, StandardTestDispatcher, fake repositories and deterministic data.
Avoid real network calls in unit tests.

### Backend Tests

Cover featured product selection and order, category filtering, rating sorting, search
matches and empty results, invalid requests, unknown product IDs, email submission,
SMTP failure and external API failures.

### Integration Tests

Verify Android through the backend and SMTP to Mailpit. Use synthetic contact information.
Never send test enquiries to real customers or sales addresses without explicit authorization.

### Manual Verification

Check startup, navigation, back stack, loading indicators, empty results, error recovery,
rotation, keyboard behavior, accessibility, product images and email delivery.

## 19. Build and Verification Commands

### Backend

Run from backend. Install dependencies only when required.

~~~bash
npm ci
npm run check
npm test
npm start
~~~

### Android

Run from android on Windows.

~~~powershell
.\gradlew.bat assembleDebug testDebugUnitTest
~~~

On Linux or macOS use the following command.

~~~bash
./gradlew assembleDebug testDebugUnitTest
~~~

### Docker

Run from the repository root.

~~~bash
docker compose up --build -d
docker compose ps
docker compose logs backend
~~~

### Local Services

- Backend at http://localhost:3000
- Health at http://localhost:3000/health
- Mailpit at http://localhost:8025
- Android emulator API at http://10.0.2.2:3000/api/

Report actual verification results. Only claim a passing build or test when executed
or when explicitly identifying recorded evidence from an earlier run.

## 20. Performance Guidelines

Avoid redundant network requests, requests during recomposition and unnecessary
object creation in composables. Use lazy product layouts and appropriate image caching.
Cancel obsolete asynchronous operations where appropriate. Keep complexity proportionate
to catalogue size. Avoid complex caching or pagination unless required by scope.

## 21. Git Guidelines

- Inspect git status before editing. Preserve existing user work.
- Keep changes focused. Avoid unrelated refactoring and editing generated files.
- Never force push or reset user changes. Never delete files without approval.
- Never commit or push without explicit authorization.

Use meaningful messages when commits are requested.

~~~text
feat: implement product catalogue home screen
feat: add product enquiry submission
fix: prevent duplicate enquiry submissions
test: cover enquiry failure and retry
docs: document local development setup
~~~

## 22. AI Usage Guidelines

Use AI for requirement analysis, architecture exploration, implementation planning,
code and test generation, debugging, review and documentation.

For each significant generated change, understand the implementation, check project
compatibility, review correctness and security, remove unnecessary complexity,
verify with appropriate tests and record significant decisions.

Maintain AI_USAGE.md with actual tools, tasks, important prompts, generated areas,
human review and corrections, verification, development time, known limitations and
deferred features. Never fabricate AI usage records or development time.

## 23. Code Review Checklist

- [ ] Requirements are satisfied.
- [ ] Architecture boundaries are respected.
- [ ] Code is readable and maintainable.
- [ ] Business logic is appropriately placed.
- [ ] Error scenarios are handled.
- [ ] No credentials are exposed.
- [ ] No unnecessary dependencies were introduced.
- [ ] Existing functionality is preserved.
- [ ] Relevant tests are added or updated.
- [ ] Relevant tests have been executed.
- [ ] Build verification has been performed.
- [ ] Documentation reflects the implementation.
- [ ] Remaining limitations are reported.

## 24. Scope and Time Management

Target development time for the assignment is 2-3 hours.

1. Required functionality includes home catalogue, categories, search, details and enquiries.
2. Reliability includes validation, loading states, error handling, retry and automated tests.
3. Delivery includes Docker configuration, local setup instructions, architecture and AI usage documentation.

Avoid out-of-scope authentication, cart, payments, wishlist, order management,
admin dashboard and unnecessary database infrastructure. Document incomplete
requirements and trade-offs.

## 25. Communication and Response Format

Use these headings for change proposals.

### Requirement

Explain what needs to be implemented.

### Existing Implementation

Describe current behavior.

### Proposed Solution

Explain the recommended approach and plan.

### Affected Files

List files to create, modify or delete.

### Proposed Diff

Show the complete unified diff.

### Impact

Explain behavior changes and risks.

### Testing Plan

Explain how to verify the changes.

### Approval

Wait for explicit user approval before editing files.

After implementation, report changes, files modified, build and test results,
known limitations and remaining tasks.

## 26. Definition of Done

A feature is complete when agreed acceptance criteria are satisfied, changes have
been reviewed and approved, implementation follows the architecture, relevant tests
and builds pass, failure scenarios are handled, required documentation is updated
and no unrelated changes are introduced. Disclose all outstanding verification.
Never mark an unverified requirement as verified.
