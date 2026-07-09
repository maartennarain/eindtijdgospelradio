# Security Policy

## Supported Versions

The current supported release line is:

```text
1.x
```

## Reporting a Vulnerability

Do not open public issues for sensitive security problems.

Contact the repository owner privately through GitHub or the official project communication channel.

## Secrets Policy

Never commit:

- keystores;
- signing passwords;
- Play upload keys;
- local `local.properties`;
- generated APK/AAB artifacts;
- private credentials.

The app should not collect personal data directly. Any future feature that introduces data collection must include a privacy and security review before implementation.
