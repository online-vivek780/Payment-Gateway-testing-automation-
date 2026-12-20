# Payment Gateway Automation Testing – Version 2

Beginner-friendly Eclipse Maven project using Java, Selenium WebDriver and TestNG.
Covers all eight requested topics: Text, Button, Checkbox, Click, Keys, Navigation, Manage and Windows.

## Import
1. Extract ZIP.
2. Eclipse → File → Import → Maven → Existing Maven Projects.
3. Select this folder and Finish.
4. Right-click project → Maven → Update Project.

## Run
Right-click `testng.xml` → Run As → TestNG Suite.
Requires JDK 11+, Eclipse, Chrome and internet on first Maven dependency download.
Selenium Manager usually handles ChromeDriver automatically.

## Topic-to-class mapping
- TextTest: enter text in Card and UPI fields.
- ButtonTest: Pay Now and Reset buttons.
- CheckboxTest: select terms and validate mandatory checkbox.
- ClickTest: click Card and UPI buttons.
- KeysTest: CTRL+A and TAB.
- NavigationTest: navigate to, back, forward and refresh.
- ManageTest: maximize, set window size, read size and delete cookies.
- WindowsTest: open a new tab, switch window handles and return.

This is a local demo only. No real payment or bank/UPI service is contacted. Use fake sample data only.