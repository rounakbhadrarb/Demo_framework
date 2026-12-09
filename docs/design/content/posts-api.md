# Community Posts API

Owner: Community squad · Status: Draft — not part of the ShopEase regression suite yet.

## Purpose
Customers can publish short posts about products they like. Posts carry tags and reactions.

## Post record
`id`, `title`, `body`, `tags` (list), `reactions` `{likes, dislikes}`, `views`, `userId`.
Post 1 is "His mother had always taught him", by user 121, tags `history`, `american`, `crime`,
with 192 likes, 25 dislikes and 305 views.

## Endpoints

| Operation | Call | Success | Failure cases |
|-----------|------|---------|---------------|
| List | `GET /posts` | 200, `total: 251` | — |
| Get one | `GET /posts/{id}` | 200 | Unknown id → 404 `Post with id '9999' not found` |
| Search | `GET /posts/search?q=love` | 200, 17 posts | — |
| Tags | `GET /posts/tag-list` | 200, 170 tag slugs | — |
| By tag | `GET /posts/tag/history` | 200, 56 posts | — |
| By user | `GET /posts/user/{userId}` | 200 (user 5 has 2 posts) | — |
| Comments of a post | `GET /posts/{id}/comments` | 200 (post 1 has 3) | — |
| Create | `POST /posts/add` | 201 with id 252 | No `userId` → 400 `User id is required` |
| Delete | `DELETE /posts/{id}` | 200 with `isDeleted: true` and `deletedOn` | — |
