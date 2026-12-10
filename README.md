# Selenium suite: in-house grid to TestMu AI Cloud, CI and HyperExecute

A small Java + Selenium + TestNG + Maven suite that tests the public
[TestMu AI eCommerce Playground](https://ecommerce-playground.lambdatest.io/).
It exists to walk through a migration in four stages. No customer data.

15 tests in 5 classes: `HomePageTest`, `SearchTest`, `ProductTest`, `CartTest`, `LoginTest`.

## Branches (one stage each, one click per diff)

| Branch | Stage | What changes |
|---|---|---|
| `main` | 0. Baseline | Tests run on a local Selenium Grid (`docker compose up -d`) |
| `step-1-cloud-grid` | 1. Cloud Grid | 3 commits: credentials as env vars, hub URL, `LT:Options` |
| `step-2-github-actions` | 2. CI | `.github/workflows/tests.yml` runs the suite on the Cloud Grid |
| `step-3-hyperexecute` | 3. HyperExecute | `hyperexecute.yaml`: autosplit, parallel run from the CLI |
| `step-4-hyperexecute-ci` | 4. Parallel in CI + handover | HyperExecute job in the workflow, `RUNBOOK.md` |

Each branch is built on the previous one, so `git diff step-1-cloud-grid..step-2-github-actions` is the whole stage.

## Run the baseline (stage 0)

```bash
docker compose up -d      # local Selenium Grid on http://localhost:4444
mvn test
```

Requires JDK 17+ and Maven 3.9+.
