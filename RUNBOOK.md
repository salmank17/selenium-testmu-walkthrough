# Runbook

How to run, extend and debug this suite. Everything here is your code and your CI. Nothing locks the suite to a vendor.

## Prerequisites

- JDK 17+, Maven 3.9+
- A TestMu AI username and access key (Profile, then Account Settings)

## Credentials

Set them as environment variables. Never put them in code, and never commit them.

```bash
export LT_USERNAME="your-username"        # PowerShell: $env:LT_USERNAME = "..."
export LT_ACCESS_KEY="your-access-key"    # PowerShell: $env:LT_ACCESS_KEY = "..."
```

In GitHub: repository, Settings, Secrets and variables, Actions. Add `LT_USERNAME` and `LT_ACCESS_KEY`.

## Run the suite

| Where | Command | Notes |
|---|---|---|
| TestMu AI Cloud Grid (sequential) | `mvn test` | One session at a time. Build name from `BUILD_NAME` (default `ps-walkthrough`) |
| Single-file demo | `mvn test -Dtest=SeleniumCloudDemo` | One test with everything in one file. Not part of `mvn test` or HyperExecute |
| One class | `mvn test -Dtest=CartTest` | Same pattern HyperExecute uses per class |
| HyperExecute (parallel) | `./scripts/hyperexecute.sh` | Downloads the CLI the first time. Linux and macOS |
| HyperExecute on Windows | see below | |
| CI | push a branch, or run **Selenium tests** from the Actions tab | Two jobs: `cloud-grid` and `hyperexecute` |

HyperExecute on Windows (PowerShell):

```powershell
Invoke-WebRequest https://downloads.lambdatest.com/hyperexecute/windows/hyperexecute.exe -OutFile hyperexecute.exe
.\hyperexecute.exe --user $env:LT_USERNAME --key $env:LT_ACCESS_KEY --config hyperexecute.yaml --download-artifacts
```

Check the YAML without running anything: add `--validate`.

## Add a test

1. Add a method annotated `@Test` to an existing class in `src/test/java/com/testmu/walkthrough/tests/`, or add a new class that `extends BaseTest`.
2. Use `driver`, `open("route=...")` and `waitVisible(By...)` from `BaseTest`. Do not create drivers in tests. `DriverFactory` is the only place that knows where the browser runs.
3. Run it: `mvn test -Dtest=YourTest`.
4. A new class is picked up by HyperExecute automatically. Discovery greps `public class` under `tests/`. Keep test classes in that folder, and keep `BaseTest` out of it.

## When something fails

1. **Open the session** on the TestMu AI dashboard. Find it by build name, then test name (the method name). Check the video, the Selenium command log, and the console and network logs.
2. **Build not found?** The build name is `BUILD_NAME`. CI sets `github-<branch>-<run>`. HyperExecute sets `ps-walkthrough-hyperexecute`.
3. **`Environment variable LT_USERNAME is not set`**: the shell or the CI secret is missing. Locally, re-export. In CI, check the repository secrets.
4. **Auth error from the hub (401 or session not created)**: wrong username or key. Regenerate the key and update the secret.
5. **Element not found or timeout**: the playground is a live public site. Open the video, confirm the page rendered, then check the locator in the test.
6. **HyperExecute job fails before any test runs**: run with `--validate`, then read the job's logs in the HyperExecute dashboard. Reports are downloaded with `--download-artifacts`.
7. **Only some classes ran on HyperExecute**: run the discovery command from `hyperexecute.yaml` by hand and check that it lists every class.

## Timings (fill in from your own runs)

| Run | Tests | Wall-clock |
|---|---|---|
| Cloud Grid, sequential | 15 | |
| HyperExecute, parallel | 15 | |

Record real numbers only. The gain from parallelism grows with suite size. On a 15-test suite expect it to be small.
