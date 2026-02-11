package com.example.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        // Khởi tạo ChromeDriver tự động
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        
        // Mở rộng cửa sổ trình duyệt
        driver.manage().window().maximize();
    }

    @AfterMethod
    public void tearDown() {
        // Đóng trình duyệt sau khi test xong
        if (driver != null) {
            driver.quit();
        }
    }
}
