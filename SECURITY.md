# Security Policy

## Supported Versions

Only the latest release of har-reader receives security fixes. Please upgrade to the
[latest version](https://central.sonatype.com/artifact/de.sstoehr/har-reader) before reporting.

| Version | Supported          |
| ------- | ------------------ |
| 4.x     | :white_check_mark: |
| < 4.0   | :x:                |

## Reporting a Vulnerability

Please **do not** open a public issue for security problems.

Report vulnerabilities privately via
[GitHub's private vulnerability reporting](https://github.com/sdstoehr/har-reader/security/advisories/new).
You can expect an initial response within 14 days. Once a fix is available, it will be released
and a GitHub security advisory will be published, crediting the reporter unless anonymity is requested.

## Verifying Releases

Every release is built and published by the [Release workflow](.github/workflows/release.yml):

- Artifacts on Maven Central and on the GitHub release are signed with GPG key
  `EF9EC95F331551288D3D97AF0F849581233BA48F` (signing subkey `3F2AF98A9D4B204C`).
- Each release carries a signed SLSA build provenance attestation. Verify a downloaded jar with:

  ```
  gh attestation verify har-reader-<version>.jar --repo sdstoehr/har-reader
  ```
- A CycloneDX SBOM (`bom.json`) is attached to every release.
