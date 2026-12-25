# Security Policy

## Project Security Principles

IsoBrowser is designed around browser isolation and safe website
investigation.

Security is a core requirement, not an optional feature.

## Current Security Limitations

This project is in early development.

It is not currently suitable for treating arbitrary malicious
websites as completely safe.

Docker isolation alone does not eliminate risks such as browser
vulnerabilities, container escapes, or malicious network activity.

## Planned Protections

- Disposable browser sessions.
- Restricted filesystem access.
- No access to personal browser profiles.
- Controlled download handling.
- Network restrictions.
- Browser activity monitoring.
- Safe handling of captured evidence.

## Reporting Vulnerabilities

If you discover a security issue, do not publish sensitive
exploit details or private data in a public issue.

Contact the project maintainer privately when a reporting
contact has been established.
