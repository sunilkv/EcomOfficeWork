# OfficeWorks · Product catalogue

A guest can browse five curated products, compare top-rated items in each category, search, open details and contact sales. Kotlin and Compose demonstrate native Android state handling. A TypeScript Express service keeps catalogue rules and SMTP configuration independent of the mobile release.

## App showcase

<video src="docs/assets/officeworks-showcase.mp4" controls width="100%"></video>

If the video does not play in your Markdown viewer, [open or download the recording](docs/assets/officeworks-showcase.mp4).

## Run locally

Install Docker Compose v2 and Android Studio Ladybug Feature Drop or newer with JDK 17 or 21, Android SDK 35 and an Android emulator (API 26+, preferably 35). First builds need internet access for dependencies. No API keys or accounts are required.

1. Start the Node.js API from the repository root with `docker compose up --build -d` (or run the backend separately; see [Alternative startup and tests](#alternative-startup-and-tests)). Check [health](http://localhost:3000/health) and inspect `docker compose logs backend` for provider selection.
2. Set the API host in [ApiConfig.kt](android/app/src/main/java/com/officework/ecom/config/ApiConfig.kt), then open the **android** directory in Android Studio, sync Gradle and run **app**:
	- Android emulator talking to a server on your computer: use `10.0.2.2` (the emulator's host-machine alias; this is the default).
	- Physical Android device on the same Wi-Fi/LAN: use your computer/server's LAN IPv4 address, and ensure port 3000 is reachable through its firewall.
	- Hosted server: use its public domain name or IP. If it serves HTTPS or uses a port other than 3000, update `BASE_URL` in `ApiConfig.kt` to the matching scheme and port. Keep `/api/` and its trailing slash.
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
