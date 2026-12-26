OrangeHRM UI Automation

A Selenium WebDriver script in Java that automates adding an employee in the OrangeHRM web application using DDT and POM.

What it does
- Reads the browser, URL and login details(CommonData) from a properties file.
- Reads the employee’s first name , middle and last name(Scripting Data) from an Excel sheet.
- Launches the browser and logs in.
- Opens the PIM module, clicks Add, enters the employee details and saves.

#Tech stack
Java
Selenium WebDriver 4.39.0
Apache POI 5.4.1 (Excel reading)
Maven
Page Object Model for the login page

#Project structure
src/main/java/PomClass/Login.java          Login page elements
src/test/java/Framework/OrangeHRM.java     Main automation script
src/test/resources/commonData.properties   Browser, URL, credentials
src/test/resources/ScriptingData.xlsx      Test data
pom.xml                                    Dependencies

#How to run
- Prerequisites: JDK 11 or later, and Chrome, Edge or Firefox.
-Clone the repository:
  >git clone https://github.com/Vishakha-ai/Automation_Projects.git
-In Eclipse: File → Import → Maven → Existing Maven Projects.
-Set browser (chrome, edge or firefox), url, username and password in commonData.properties.
-Right-click OrangeHRM.java → Run As → Java Application.

#Planned improvements
  -Convert the script into TestNG tests with assertions
  -Replace Thread.sleep with explicit waits
  -Extend the Page Object Model to the PIM pages
  -Read all employee fields from Excel
  -Add multiple employees
