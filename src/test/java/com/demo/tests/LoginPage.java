package com.demo.tests;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.demo.util.ExcelWriter;


public class LoginPage {
    WebDriver driver;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void loginWithDBData() throws Exception {
        List<String[]> users = FetchUsers.getUsersFromDB();

        for (String[] userData : users) {
            String username = userData[0];
            String password = userData[1];

            driver.get("https://parabank.parasoft.com/parabank/index.htm"); // change to your login page

            driver.findElement(By.name("username")).sendKeys(username);
            driver.findElement(By.name("password")).sendKeys(password);
            driver.findElement(By.cssSelector("input[type='submit']")).click();

            // simple validation (adjust for your site)
            boolean loginSuccess = driver.getPageSource().contains("Welcome") || driver.getPageSource().contains("Accounts Overview");

            // write to Excel
            ExcelWriter.writeResult(username, loginSuccess ? "PASS" : "FAIL");

            driver.findElement(By.linkText("Log Out")).click(); // logout step
        }
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}


