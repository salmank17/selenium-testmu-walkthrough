# Selenium tests on TestMu AI: Cloud Grid, GitHub Actions and HyperExecute

A Java + Selenium + TestNG + Maven project that tests the public
[TestMu AI eCommerce Playground](https://ecommerce-playground.lambdatest.io/).
It has 15 tests in 5 classes: `HomePageTest`, `SearchTest`, `ProductTest`, `CartTest`, `LoginTest`.

Everything for the demo is on `main`:

| Part | Where |
|---|---|
| Cloud Grid demo (one file) | `demo/SeleniumCloudDemo.java`: credentials, hub URL, capabilities and test steps together. Run: `mvn test -Dtest=SeleniumCloudDemo` |
| Cloud Grid, full suite | `DriverFactory.java` (hub URL and `LT:Options`), `Credentials.java` |
| GitHub Actions | `.github/workflows/tests.yml` |
| HyperExecute | `hyperexecute.yaml`, `scripts/hyperexecute.sh` |
| How to run, add a test, fix a failure | `RUNBOOK.md` |

## Quick start

```bash
export LT_USERNAME="your-username"
export LT_ACCESS_KEY="your-access-key"
mvn test                      # Cloud Grid, one test at a time
./scripts/hyperexecute.sh     # HyperExecute, in parallel
```

Requires JDK 17+ and Maven 3.9+.

## Step-by-step history (optional)

The `step-1-cloud-grid` to `step-4-hyperexecute-ci` branches and the `stage-0` to `stage-4` tags
show how the project was built, one change at a time. `stage-0` is the original run on a local grid.

*Last updated for the CI demo*