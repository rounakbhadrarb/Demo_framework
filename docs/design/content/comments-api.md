# Comments API

Owner: Community squad · Status: Draft

## Comment record
`id`, `body`, `postId`, `likes`, `user` `{id, username, fullName}`. Comment 1 reads
"This is some awesome thinking!" on post 242 by user 105 (`emmac`, Emma Wilson).

## Endpoints

| Operation | Call | Success | Failure cases |
|-----------|------|---------|---------------|
| List | `GET /comments` | 200, `total: 340` | — |
| Get one | `GET /comments/{id}` | 200 | Unknown id → 404 `Comment with id '99999' not found` |
| For a post | `GET /comments/post/{postId}` | 200 (post 1 has 3) | — |
| Add | `POST /comments/add` `{body, postId, userId}` | 201 with id 341; `user` is expanded from `userId` | No `postId` → 400 `Post id is required` |

## Moderation notes
Moderators (`role: moderator`) will later be able to hide comments; that endpoint is not designed yet.
