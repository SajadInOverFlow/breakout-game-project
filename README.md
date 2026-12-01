# Breakout Game Project

Advanced Programming course project, University of Tehran. Phase 1.

## Platform

- Java 11 (LTS)
- ACM Java Task Force library + Swing (`lib/acm.jar`, the course's official track)

## Build and run

```sh
make        # compile into out/
make run    # compile and start
make clean  # delete out/
```

## Layout

| Path | Purpose |
|---|---|
| `src/ap/project/Main.java` | Entry point |
| `src/ap/project/model/` | Game state and rules, no graphics imports |
| `src/ap/project/view/` | Drawing only, no game logic |
| `src/ap/project/controller/` | Game loop, input, coordination |
| `src/ap/project/storage/` | High-score storage |
| `lib/` | Third-party jars |
| `docs/` | Assignment spec |

## Commits

Conventional prefixes: `feat:`, `fix:`, `refactor:`, `docs:`, `chore:`.
