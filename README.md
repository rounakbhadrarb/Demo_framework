# Demo_framework — ShopEase API tests

A small Cucumber + REST Assured test suite for the public [DummyJSON](https://dummyjson.com)
API, used as the target project for the
**[Automated Test Agent](https://github.com/rounakbhadrarb/Automated_Test_Agent)**
(M.Tech dissertation, BITS Pilani WILP). The API is treated as the back end of a fictional
online shop, *ShopEase*.

## Stack

Java 17 · Gradle (wrapper) · Cucumber 7 (JUnit Platform) · REST Assured 5 · AssertJ ·
PicoContainer for dependency injection.

## Running the tests

```bash
./gradlew test                                   # everything
./gradlew test -Dtags="@products and @negative"  # tag expression
./gradlew test -Dtags="@STORY-101"               # scenarios generated for one story
./gradlew test -DbaseUrl=https://dummyjson.com   # override the base URL
```

Reports: `build/reports/cucumber/cucumber.html` (also JSON) and `build/test-results/test/`.
DummyJSON simulates writes (POST/PUT/DELETE) and does not persist them.

## Layout

```
src/test/java/com/demo/framework/
  RunCucumberTest.java          JUnit Platform suite
  config/ client/ context/      configuration, REST client, per-scenario state
  stepdefinitions/<module>/     CommonStepDef, ProductsStepDef, CartsStepDef, AuthStepDef
src/test/resources/
  features/<module>/*.feature   products, carts, auth
  framework.properties          baseUrl, timeout
docs/design/                    23 design documents: module APIs, detailed contracts, ADRs,
                                NFRs, glossary, testing strategy (RAG corpus for the agent)
.agent/skills/                  per-module skill files read by the agent
.agent/stories.json             demo user stories (local tracker)
```

## Demo stories

| Story | Module | Agent mode |
|-------|--------|------------|
| STORY-100 | auth | already covered |
| STORY-101 | products — browse by category | append |
| STORY-102 | products — update and delete | append |
| STORY-103 | auth — refresh token | append |
| STORY-104 | users — customer look-up | create new feature + StepDef |
| STORY-105 | products — sorting, field selection, paging | append |
| STORY-106 | products — product detail (SKU, MOQ, policies, reviews) | append |
| STORY-107 | carts — create and replace cart lines | append |
| STORY-108 | users — nested collections and filters | append |
| STORY-109 | auth — protected `/auth/...` resources | append |
| STORY-110 | users — register, correct and close accounts | append |

STORY-105…110 were written for the agent's evaluation: their acceptance criteria rely on facts
documented only in `docs/design/` (not in the skill files), so they measure what the RAG stage adds.

Stories can also be raised as GitHub issues in this repository with the `automated-test`
label and an *Acceptance Criteria* list in the body.

Reset after a demo run: `git checkout -q . && git clean -fdq && git clean -fqX -- '*.bak'`
