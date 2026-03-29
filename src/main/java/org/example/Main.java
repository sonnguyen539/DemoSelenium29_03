package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Main {
    public static void main(String[] args){
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.get("https://www.saucedemo.com/");

        //Tao Object
        LoginPage loginPage = new LoginPage(driver); //LoginPage loginPage => Object; LoginPage(driver) => Contractor;
        loginPage.enterUserName("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();

        if (loginPage.isLoginSuccess()){
            for(int i=0;i<10;i++){
                System.out.println("TotoChan Coding At The Window");
            }
        }else {
            System.out.println("Fail");
        }

//        driver.quit();
        System.out.println("Son");
        System.out.println("Son");
        System.out.println("Son");
        System.out.println("Son");
        System.out.println("Son");
    }
}
