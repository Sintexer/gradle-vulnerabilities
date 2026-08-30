# gradle-vulnerabilities

A small multi-module Gradle/Spring Boot project used to test and demonstrate
detecting and remediating known vulnerabilities (CVEs) in dependencies.

## Modules

- `platform-bom` — a `java-platform` module that pins/constrains shared dependency versions.
- `common-lib` — a shared library consumed by the services.
- `catalog-service` / `order-service` — Spring Boot services that depend on `common-lib` and `platform-bom`.

## Vulnerability scanning

CI (`.github/workflows/ci.yml`) runs [OSV-Scanner](https://github.com/google/osv-scanner)
against the project to detect vulnerable dependencies. Remediation is tracked in
`plan-review.json`, which lists proposed version bumps/constraints per module along
with the vulnerability IDs each change resolves.

Note: Gradle dependency locking was intentionally removed so that dependency version
bumps (e.g. CVE remediation) don't fail CI on stale lockfiles.
