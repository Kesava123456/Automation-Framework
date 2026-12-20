# New Automation Project MCP

| ID | Target | Steps | Expected result | Groups |
| --- | --- | --- | --- | --- |
| DEMO-01 | Local task form | Enter Review build and click Save | Saved Review build | smoke, regression |
| DEMO-02 | Local task form | Submit three spaces | Enter a task | regression |
| DEP-01 | Configured test environment | Open UI_BASE_URL in a fresh browser | Title matches UI_EXPECTED_TITLE within the configured wait | deployment |
| BANK-01 | [SecureBank](https://qaplayground.com/bank/login) | Sign in with the standard test account, verify the dashboard and select Logout | Dashboard URL, personalized welcome and active Logout button appear. Logout returns to the login form. | bank |

## Application scenarios

For each new case, include an ID, environment, required user role, test data, steps, expected result, cleanup and suite. Keep credentials out of this file.
