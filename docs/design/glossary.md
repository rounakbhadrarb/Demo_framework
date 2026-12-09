# Glossary

| Term | Meaning |
|------|---------|
| Envelope | The wrapper of a collection response: `{ "<items>": [...], "total", "skip", "limit" }` |
| Line | One product inside a cart, with its own quantity and total |
| Merge | Cart update mode that keeps the existing lines (`"merge": true`) |
| PDP | Product detail page, served by `GET /products/{id}` |
| Simulated write | A POST/PUT/PATCH/DELETE whose response shows the change although nothing is stored |
| Slug | URL-safe category name such as `smartphones` |
| Soft delete | Delete that returns the record with `isDeleted: true` and `deletedOn` |
| Access token | Short-lived JWT from `/auth/login`, sent as `Authorization: Bearer <token>` |
| Refresh token | Longer-lived token exchanged at `/auth/refresh` for a new pair |
| Admin / moderator | Values of the user `role` field that unlock back-office screens |
