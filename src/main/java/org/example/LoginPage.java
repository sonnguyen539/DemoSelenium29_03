package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver webDriver;

    //contractor
    public LoginPage(WebDriver driver){
        this.webDriver = driver;
    }

    //method nhap username -> Goi method, truyen vao userName => webDriver cua class se xu ly
    public void enterUserName(String username){
        webDriver.findElement(By.id("user-name")).sendKeys(username);
    }

    //Method nhap password; sendKeys = Nhap data
    public void enterPassword (String password){
        webDriver.findElement(By.id("password")).sendKeys(password);
    }

    //Method click Action login
    public void clickLogin(){
        webDriver.findElement(By.id("login-button")).click();
    }

    public boolean isLoginSuccess(){
        return webDriver.getCurrentUrl().contains("inventory");
        //Dm nó. Sau khi nhập User, pass, ấn login => Redirect đến link https://www.saucedemo.com/inventory.html
        // => Url có chứa enpoint "inventory" => Method trả về giá trị True

    }
}
