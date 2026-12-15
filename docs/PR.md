# OfficeWorks — Android product discovery and sales enquiries

## Review path

Start with the README. Browse five curated products, compare a category, search by title, open details and submit an enquiry. Check Mailpit for the matching product and reply address.

## Design

Compose collects per-destination state from ViewModels. Node owns catalogue policy and the sales recipient. A startup snapshot makes the demo usable when Fake Store blocks requests. The fallback has different products. Pin OFFLINE=true for a repeatable review.

## Evidence

Eight backend tests cover selection, category grouping, search, product lookup, images, enquiry validation, delivery failures and provider selection. Four JVM tests cover form and retry states. A fifth test exercises the Retrofit client against the running stack. The captured message was inspected in Mailpit.

## Remaining verification

Check rendering and navigation in the emulator, time setup on a clean machine, and confirm live upstream behaviour where accessible. Review the AI usage and time log before submission.
