# Framework structure

| Location | Responsibility |
| --- | --- |
| src/main/java/automation/config | Settings and environment selection |
| src/main/java/automation/drivers | Chrome and Edge creation |
| src/main/java/automation/pages | Base page, SecureBank and local form interactions |
| src/main/java/automation/listeners | TestNG lifecycle callbacks registered through META-INF/services |
| src/main/java/automation/reports | Extent Spark results and screenshots |
| src/test/java/automation/base | Browser setup and teardown for each method |
| src/test/java/automation/tests | Login, deployment and local demo tests |
| src/test/resources | Configuration, TestNG suites, Log4j2 and test data |

Folders containing only .gitkeep reserve space for future work. The case inventory remains in [Testcases.md](../Testcases.md).

## Configuration

Select local (default), qa, dev or staging with `-Denv=qa` or UI_ENV. Java properties override environment variables, then configuration files and built-in defaults. QA supplies the public bank login URL and title for DEP-01. Set UI_BASE_URL and UI_EXPECTED_TITLE for other deployment targets. BANK-01 always uses the fixed QA Playground site.

## TestNG suites

Open XML files in a TestNG-enabled IDE or use the commands below. Match the Maven group to the XML filter. Smoke runs DEMO-01, regression runs both demo cases and sanity runs BANK-01.

```powershell
.\mvnw.cmd test -Dsuite=smoke "-Dsurefire.suiteXmlFiles=src/test/resources/suites/smoke.xml"
.\mvnw.cmd test -Dsuite=regression "-Dsurefire.suiteXmlFiles=src/test/resources/suites/regression.xml"
.\mvnw.cmd test -Dsuite=bank "-Dsurefire.suiteXmlFiles=src/test/resources/suites/sanity.xml"
```

Use `.\Run-AllChrome.ps1` for all groups including deployment. The launcher uses a clean build so obsolete compiled tests cannot run after package moves.
