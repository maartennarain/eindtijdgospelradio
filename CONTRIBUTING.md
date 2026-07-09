# Contributing

This project is maintained as a focused Android app for Eindtijd Gospel Radio.

## Principles

- Keep the app simple.
- Protect the live listening journey.
- Do not add platform features unless explicitly approved.
- Do not change the stream URL or website URL without owner approval.
- Do not commit signing keys, passwords, generated APKs, or local machine files.

## Local Setup

1. Install JDK 17.
2. Install Android SDK API 36.
3. Configure `ANDROID_HOME` or create local-only `local.properties`.
4. Run:

```bash
./gradlew assembleDebug
./gradlew lintDebug
```

## Branching

Use GitFlow:

- branch from `develop` for normal work;
- use `feature/*` for changes;
- use `release/*` for release stabilization;
- use `hotfix/*` for urgent production fixes from `master`;
- merge completed work back through pull requests.

Current production version is `v1.0.0`.

## Pull Request Checklist

- [ ] Scope is focused.
- [ ] Build passes.
- [ ] Lint has no release-blocking issues.
- [ ] UI still fits on mobile portrait screens.
- [ ] Playback behavior is preserved.
- [ ] Background playback default remains OFF.
- [ ] No secrets or APK artifacts are committed.
- [ ] Documentation updated when behavior changes.

## Commit Style

Use concise imperative commit messages, for example:

```text
Improve mobile radio layout
Fix stream retry state
Document release process
```
