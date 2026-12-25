# IsoBrowser

IsoBrowser is an isolation-first browser project designed to help
users investigate unfamiliar and potentially risky websites.

It is intended to complement everyday browsers such as Safari,
Firefox, and Chrome, not replace them.

## Project Goals

- Provide isolated browser sessions.
- Support manual website browsing.
- Inspect website requests and responses.
- Monitor redirects, downloads, and browser activity.
- Capture evidence such as screenshots and inspection results.
- Eventually support authorized automated security testing.

## Technology

- Java 21
- Maven
- Microsoft Playwright
- Chromium
- Docker
- Git and GitHub

## Security Philosophy

Isolation is a core design requirement.

The project aims to restrict browser access to the host system,
use disposable browser sessions, and introduce additional
filesystem and network protections.

Docker is one security layer, not a guarantee against all attacks.

## Project Status

Early development — foundational project setup.

## Planned Development

1. Project foundation and development environment.
2. Isolated browser launch.
3. Manual browsing and navigation.
4. Website inspection and monitoring.
5. Evidence collection and reporting.
6. Desktop interface.
7. Authorized automated security testing.

## Disclaimer

IsoBrowser is an educational and research project.
Automated security testing should only be performed on systems
for which the user has authorization.
