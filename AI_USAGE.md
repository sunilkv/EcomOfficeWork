# AI usage and time log

The assistant generated planning documents, code and tests. Candidate review and timing still need to be recorded.

Tool used so far is OpenAI Codex in chat with workspace tools. The exact model identifier has not been verified. No repository-specific agent instruction files were used. The [requirements](docs/REQUIREMENTS.md) and [architecture](docs/ARCHITECTURE.md) are the working specification.

## Key interactions to date

1. Clarified Android and backend scope by checking the challenge PDF against the Android role described in chat. Selected Kotlin and Node.js.
2. Asked for product requirements before coding. Separated the five acceptance criteria from decisions such as category ranking and optional phone.
3. Requested Clean MVVM for Android. Placed Android repository interfaces in a pure Kotlin domain and assigned catalogue rules to Node.js.

4. The Fake Store access question prompted a live-first adapter and deterministic fallback. Local HTTP 403 was reproduced without adding credentials.
5. Integration testing used the Android Retrofit client to submit a synthetic enquiry, followed by checking the recipient and reply address in Mailpit.

## Corrections

The initial AI response speculated about integrating an LLM and omitted the backend from its suggested deliverables before it could read the attachment. Checking pages 1–2 established that AI tools are required during development and that a backend is mandatory. The acceptance criteria contain no in-app AI feature. The design now includes a Node.js service and no model credentials.

The first build used inconsistent JVM targets (Java 8 and Kotlin 21). Gradle caught the mismatch. Both targets are now 17. The first container started with root-owned copies of restrictive workspace files. A runtime permission error exposed this. Docker now copies application files with node ownership. The repeated JVM integration test and SMTP inbox check succeeded.

## Time record

Workspace timestamps in UTC show design commits around 07:40–07:42 and implementation around 08:48–09:00 including testing and review. The gap includes idle time. Build and test runs overlapped authoring. These are environment observations only. The candidate’s actual planning, building, testing and review totals are still unrecorded and must be added before submission.
