package com.example.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GoogleSearchTest extends BaseTest {

    @Test
    public void testGoogleSearch() {
        // Bước 1: Mở website Google
        driver.get("https://www.google.com");
        
        // Bước 2: Tìm kiếm input box và nhập từ khóa "Selenium"
        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys("Selenium");
        
        // Bước 3: Nhấn Enter hoặc click Search button
        searchBox.submit();
        
        // Bước 4: Chờ và kiểm tra kết quả
        // Tìm phần tử chứa kết quả tìm kiếm
        WebElement results = driver.findElement(By.id("result-stats"));
        
        // Bước 5: Assertion - Kiểm tra kết quả không rỗng
        Assert.assertNotNull(results, "Không tìm thấy kết quả tìm kiếm");
        Assert.assertTrue(results.getText().contains("results"), 
            "Kết quả không chứa từ 'results'");
        
        System.out.println("✓ Test Google Search thành công!");
        System.out.println("Kết quả: " + results.getText());
    }
}
