# Acceptance criteria and verification plan

Source is the four-page AI-Native Engineer brief, pages 2–3. These are planned tests. Product rules beyond the brief are recorded in [Decisions](../DECISIONS.md).

| ID | Required behaviour | Verification |
|---|---|---|
| FR-01 | Home displays the five products chosen by the business. | Configure five distinct IDs including a low-rated item. Assert exactly those five appear in order. Change the list and check again. |
| FR-02 | Opening a category shows top-rated and additional products in that category. | Mix categories and tied ratings. Verify correct grouping, no overlap, no omissions or foreign products. Test zero to three items separately. |
| FR-03 | Pressing Search returns only matching products. | Check title-only and description-only matches, mixed case, surrounding spaces, blank input, unrelated records and zero results. |
| FR-04 | Tapping a tile opens its details. | Navigate from home, category and search. Verify the selected ID, image, title, category, price, description, rating, review count and Enquire action. Back restores the previous list. |
| FR-05 | Submitting contact details from a product sends sales an email and shows thanks. | Verify recipient, product and contact fields in Mailpit. Repeat with invalid fields, unknown product, double tap and unavailable SMTP. Confirm no false success and retain input for retry. |

## Supporting behaviour

Show progress, empty results, recoverable errors, retry and image placeholders. Test rotation during submission, back navigation, labelled controls and large text. Use fake dependencies for deterministic service and ViewModel tests, then exercise emulator → local API → Mailpit. Check network traffic for direct upstream requests.

## Engineering constraints

One Android client and one Node.js backend. Route all product data through the backend. Keep infrastructure AWS-compatible, avoid committed secrets and use example configuration. Verify account-free local startup in under ten minutes. Use AI to plan and build, review generated work, and record decisions, actual time and cuts. Target two to three hours. See README for submission steps.
