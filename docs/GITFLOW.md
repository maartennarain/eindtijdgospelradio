# GitFlow

This repository uses a lightweight GitFlow model with semantic versioning.

## Branches

### `master`

Production branch.

- Contains production-ready code.
- Releases are tagged from this branch.
- Current production app version: `v1.0.0`.
- Direct commits should be limited to release administration or emergency fixes.

### `develop`

Integration branch.

- Day-to-day development merges here first.
- Feature branches are created from `develop`.
- Release branches are created from `develop` when preparing a version.

### `feature/*`

Used for normal development work.

Example:

```text
feature/improve-player-ui
```

Flow:

```text
develop -> feature/* -> develop
```

### `release/*`

Used to stabilize a release candidate.

Example:

```text
release/1.1.0
```

Flow:

```text
develop -> release/* -> master + develop
```

Release branches may contain only:

- version bump;
- release notes;
- QA fixes;
- documentation directly related to the release.

### `hotfix/*`

Used for urgent production fixes.

Example:

```text
hotfix/1.0.1-stream-retry
```

Flow:

```text
master -> hotfix/* -> master + develop
```

## Semantic Versioning

Versions use:

```text
MAJOR.MINOR.PATCH
```

Tags use a `v` prefix:

```text
v1.0.0
```

Rules:

- MAJOR: breaking product or release-line changes.
- MINOR: backward-compatible user-facing additions.
- PATCH: backward-compatible fixes and documentation-only release corrections.

Android requirements:

- `versionName` must match the SemVer version without the `v` prefix.
- `versionCode` must increase for every Play Store upload.
- `VERSION` must match `versionName`.

## Current Version

```text
VERSION: 1.0.0
Git tag: v1.0.0
Android versionName: 1.0.0
Android versionCode: 1
```

## Release Command Checklist

For a future release:

```bash
git checkout develop
git pull
git checkout -b release/X.Y.Z
```

Update:

- `VERSION`
- `app/build.gradle.kts`
- `CHANGELOG.md`

Validate:

```bash
./gradlew clean
./gradlew assembleDebug
./gradlew lintDebug
./gradlew assembleRelease
```

Merge and tag:

```bash
git checkout master
git merge --no-ff release/X.Y.Z
git tag -a vX.Y.Z -m "Eindtijd Gospel Radio Android vX.Y.Z"
git checkout develop
git merge --no-ff release/X.Y.Z
```

Push:

```bash
git push origin master develop
git push origin vX.Y.Z
```
