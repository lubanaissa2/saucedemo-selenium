# Saucedemo Selenium Tests (Java + Maven)

UI tests for https://www.saucedemo.com/ using Selenium, JUnit5, and GitHub Actions.

## Requirements
- Java 11+
- Maven
- Chrome installed

## Run tests locally
```bash
mvn test
```

## GitHub Actions
Runs on every push to main or PR.

## GitHub upload
```bash
git init
git add .
git commit -m "Initial commit - Saucedemo Selenium Tests"
git branch -M main
git remote add origin https://github.c<lubanaissa2>/saucedemo-selenium.git
git push -u origin main
```
