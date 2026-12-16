Password is set via Run-EditConfigurations-Environment Variables (this works only for test runner)
Set the env variable via PowerShell ( Both commands must run in the same window, since the variable disappears when the window closes.)
$env:LETSSHOP_PASSWORD="YourPassword"
mvn clean test


A static field has one copy shared by every instance, so all scenarios read and write the same data. 
In parallel runs, scenarios overwrite each other's values, causing random failures or false passes. 
Even when running one at a time, static data carries over from the previous scenario, making tests depend on run order.
Non-static fields, created fresh per scenario by PicoContainer, give each scenario its own isolated data."

JSON when engineers own the test data and it lives in Git.
Excel when non-technical people (business analysts, manual testers) need to create and edit the data themselves.
API vs UI: Test server-side business rules, negative/data-heavy cases, auth and permissions through the API: faster, stable, and it reaches cases the UI can't (another user's order, bad tokens).
Keep UI tests for what the user sees: rendering, client-side validation (e.g. LOG-04), toasts, and one E2E journey. Check where a rule lives (browser or server) before moving a test.
Use the API for UI test setup and cleanup (login token, create and delete orders).