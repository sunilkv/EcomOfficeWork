# Aisle · Product catalogue

A guest can browse five curated products, compare top-rated items in each category, search, open details and contact sales. Kotlin and Compose demonstrate native Android state handling. A TypeScript Express service keeps catalogue rules and SMTP configuration independent of the mobile release.

## Run locally

Install Docker Compose v2 and Android Studio Ladybug Feature Drop or newer with JDK 17 or 21, Android SDK 35 and an Android emulator (API 26+, preferably 35). First builds need internet access for dependencies. No API keys or accounts are required.

1. From the repository root run `docker compose up --build -d`. Check [health](http://localhost:3000/health) after startup and inspect `docker compose logs backend` for provider selection.
2. Open the **android** directory in Android Studio. Sync Gradle and run **app** on the emulator. The debug build uses http://10.0.2.2:3000, the emulator alias for the host machine.
3. Open a featured item, choose **Enquire**, enter a test name and email, then submit. Verify the thank-you screen and the product details in [Mailpit](http://localhost:8025). Mail stays local. Use synthetic contact data.
4. Run `docker compose down` to stop the stack and remove the temporary inbox.

Optional settings are in [.env.example](.env.example). Copy to .env in the repository root for Compose. FEATURED_IDS must contain five distinct valid IDs. SALES_EMAIL defaults to sales@example.com. OFFLINE=true selects bundled demo data. Restart with `docker compose up -d --force-recreate backend` after changes.

## Alternative startup and tests

If Docker cannot download npm dependencies, start only Mailpit with `docker compose up -d mailpit`. From backend run `npm ci` and `npm start` with Node.js 22.12+ or 24. This mode reads backend/.env and uses 127.0.0.1:1025 for SMTP. Keep port 3000 free.

- Backend from backend/ — `npm ci && npm run check && npm test`.
- Android from android/ — `./gradlew assembleDebug testDebugUnitTest`. On Windows use gradlew.bat.
- With the local stack running, execute `TEST_LOCAL_STACK=true ./gradlew testDebugUnitTest --rerun-tasks` from android/ in a POSIX shell. This sends a test enquiry to Mailpit.
- Manual walkthrough — [acceptance checklist](docs/REQUIREMENTS.md). Try a word from a product title, an unmatched term and a category. Stop Mailpit to check error recovery, then start it again.

## Verification and limits

The debug APK built. Eight Node tests, four Android JVM tests and one Retrofit integration test passed. The integration message reached Mailpit. The cloud environment returned HTTP 403 from Fake Store, so the live adapter was tested with simulated responses. Docker here needed a cached npm install during image build. Host npm installation worked. Emulator rendering and the ten-minute fresh-machine setup target remain unverified.

[Architecture](docs/ARCHITECTURE.md) · [API](docs/API.md) · [Decisions](DECISIONS.md) · [AI and time record](AI_USAGE.md)
