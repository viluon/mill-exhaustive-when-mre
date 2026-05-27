# Mill incremental Kotlin repro

Minimal repro for branch-switch incremental compilation with Kotlin exhaustive `when` checks.

## Versions

- Mill: `1.1.6-33-43d8dd`
- Kotlin: `2.3.21`
- `consumer.kotlincUseBtApi`: `true`
- `consumer.kotlinUseEmbeddableCompiler`: `true`

## Repro steps

```bash
git checkout main
./mill --no-server clean consumer
./mill --no-server consumer.compile

git checkout feature-add-sealed-cases
./mill --no-server consumer.compile
./mill --no-server clean consumer
./mill --no-server consumer.compile
```

## Expected

Second `./mill --no-server consumer.compile` fails after branch switch because upstream model modules add new sealed cases and `consumer` still has non-exhaustive `when` expressions.

## Actual

Second `./mill --no-server consumer.compile` succeeds. After `./mill --no-server clean consumer`, same compile fails with non-exhaustive `when` errors.

## Notes

- `main` compiles cleanly.
- `feature-add-sealed-cases` adds one new nested subtype to `InputCommandFailedReason` and two new nested subtypes to `OutputEvent.Widget`.
- After successful branch-switch compile on `feature-add-sealed-cases`, class files under `out/consumer/compile.dest/classes` stay unchanged.
- After cleaning only `consumer`, same compile fails with:
  - `'when' expression must be exhaustive. Add the 'is ChangeWidgetInactiveFailureWrapper' branch or an 'else' branch.`
  - `'when' expression must be exhaustive. Add the 'is WeekendActiveChangedToInactive', 'is WithinDayActiveChangedToInactive' branches or an 'else' branch.`
