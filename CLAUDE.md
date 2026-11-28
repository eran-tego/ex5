# ex5

Small Java 17 / Maven project. Package root: `com.example`.

## Workflow

- Verify every change with `mvn -q test` and finish on green.
- Every public method in `src/main` gets a JUnit 5 test in the mirrored package under `src/test`.
- Run the app with `mvn -q package && java -jar target/ex5-1.0-SNAPSHOT.jar`; `App` is the jar's main class (set in `pom.xml`).

## Conventions

- Invalid input throws `IllegalArgumentException` with a human-readable message (see `Calculator.divide`).
- Target Java 17 language features only: the build uses `maven.compiler.release=17`.

## MCP servers

Defined in `.mcp.json`:
- `context7`: current library docs (JUnit, Maven plugins). Reach for it before guessing an API or plugin version.
- `deepwiki`: Q&A over public GitHub repos' docs.
