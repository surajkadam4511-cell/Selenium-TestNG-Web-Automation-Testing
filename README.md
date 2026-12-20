# Selenium TestNG Web Automation Testing

## Project Overview

This project is a web application automation testing project developed using **Java, Selenium WebDriver, and TestNG**. It automates different web application functionalities to verify that web elements and browser operations work correctly.

The project uses [The Internet](https://the-internet.herokuapp.com/) website as the testing platform.

## Technologies Used

- Java
- Selenium WebDriver
- TestNG
- ChromeDriver
- Eclipse IDE
- Maven (if configured)

## Project Structure

```text
Selenium-TestNG-Web-Automation-Testing
│
└── src
    └── test
        └── java
            └── com
                └── test
                    └── SeleniumTest.java
│
├── pom.xml
└── README.md
```

## Testing Modules

This project covers the following eight testing modules:

| No. | Module | Description |
|---|---|---|
| 1 | Text Testing | Enters text into an input field and verifies the value. |
| 2 | Button Testing | Checks whether a button is displayed on the webpage. |
| 3 | Checkbox Testing | Selects a checkbox and verifies its status. |
| 4 | Click Testing | Clicks a button and verifies the resulting element. |
| 5 | Keyboard Keys Testing | Performs keyboard actions using Selenium Keys. |
| 6 | Navigation Testing | Tests browser navigation, back, forward, and refresh. |
| 7 | Manage Testing | Tests browser window settings, cookies, and timeouts. |
| 8 | Windows Testing | Opens a new browser window and switches between windows. |

## TestNG Annotations Used

- `@Test` – Defines and executes test cases.
- `@BeforeMethod` – Runs before every test method to launch the browser.
- `@AfterMethod` – Runs after every test method to close the browser.

## Assertions Used

TestNG assertions are used to verify expected results.

- `Assert.assertEquals()`
- `Assert.assertTrue()`

## How to Run the Project

1. Clone or download this repository.
2. Open the project in Eclipse IDE.
3. Make sure Java and Selenium dependencies are configured.
4. Ensure ChromeDriver is compatible with your Chrome browser.
5. Open `SeleniumTest.java`.
6. Right-click the file.
7. Select **Run As → TestNG Test**.
8. The test cases will execute automatically.

## Website Used for Testing

[https://the-internet.herokuapp.com/](https://the-internet.herokuapp.com/)

## Learning Outcomes

- Understanding Selenium WebDriver.
- Writing automated test cases using TestNG.
- Working with different web elements.
- Performing browser navigation and window handling.
- Using assertions to validate test results.
- Understanding browser setup and teardown.


## Conclusion

This project demonstrates the use of Selenium WebDriver and TestNG for automating web application testing. It provides practical experience in browser automation, test case execution, and functional validation.
