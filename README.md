# Mobility CRM Automation

Multi-module Maven test-automation framework.

| Module | What it is | Main tools |
|---|---|---|
| `common` | Shared code: DB access, models, logger, test-data generator | JDBC, DataFaker |
| `api-framework` | REST API tests | RestAssured, Cucumber, JUnit 4, Allure |
| `ui-framework` | Browser tests (depends on the two modules above) | Selenium 4, Cucumber, TestNG, Extent Reports |

## Before you run anything
1. Install **JDK 17** and **Maven 3.9+** (and Chrome).
2. Search the project for `CHANGE_ME`, `<your-host>`, `<db-host>`, `<db-name>` – these are placeholders that replace secrets
   which were removed before publishing. Fill them in **locally only** (never commit real values).
3. Copy the binary test files listed in `ui-framework/src/test/resources/testdata/README.md`.

## Build and run
```bash
mvn clean install -DskipTests                     # from the repo root: builds all modules
cd ui-framework
mvn clean test -Denv=sit -Dbrowser=chrome         # UI tests (TestRunner)
cd ../api-framework
mvn clean test                                    # API tests (JUnit runner)
mvn allure:serve                                  # API report
```
UI reports: `ui-framework/target/extent-report/`, PDF in `ui-framework/target/reports/`.

Optional: the *Build check* workflow (Actions tab, run manually) compiles everything on GitHub, so you can verify the code without installing anything locally.
