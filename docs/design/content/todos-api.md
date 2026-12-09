# Todos API

Owner: Customer support tooling · Status: Draft — used by the internal support board only.

## Record
`id`, `todo` (text), `completed` (boolean), `userId`. Todo 1 is
"Do something nice for someone you care about", not completed, user 152.

## Endpoints

| Operation | Call | Success | Failure cases |
|-----------|------|---------|---------------|
| List | `GET /todos` | 200, `total: 254` | — |
| Random | `GET /todos/random` | 200, one todo | — |
| Get one | `GET /todos/{id}` | 200 | Unknown id → 404 `Todo with id '9999' not found` |
| By user | `GET /todos/user/{userId}` | 200 (user 5 has none: `total: 0`) | — |
| Add | `POST /todos/add` `{todo, completed, userId}` | 201 with id 255 | No `userId` → 400 `User id is required` |
| Update | `PUT /todos/{id}` `{completed: true}` | 200 with the merged todo | — |
| Delete | `DELETE /todos/{id}` | 200 with `isDeleted: true` and `deletedOn` | — |
