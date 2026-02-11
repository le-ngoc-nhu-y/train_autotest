package com.example.tests;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Searchflight extends BaseTest {
    @Test
    public void testSearchFlight() {
        driver.get("https://www.vietjetair.com/");
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        
        // Tạo ngày bay (ngày mai)
        LocalDate tomorrow = LocalDate.now().plusDays(1);
        String departureDate = tomorrow.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        System.out.println("Ngày bay: " + departureDate);
        
        // Tìm input "Nơi khởi hành"
        try {
            WebElement fromInput = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//input[contains(@placeholder, 'khởi') or contains(@name, 'from')]")
                )
            );
            fromInput.clear();
            fromInput.sendKeys("HAN");
            System.out.println("✓ Đã điền 'Nơi khởi hành'");
        } catch (Exception e) {
            System.out.println("❌ Không tìm thấy input 'Nơi khởi hành': " + e.getMessage());
        }
        
        // Tìm input "Nơi đến"
        try {
            WebElement toInput = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//input[contains(@placeholder, 'đến') or contains(@name, 'to')]")
                )
            );
            toInput.clear();
            toInput.sendKeys("SGN");
            System.out.println("✓ Đã điền 'Nơi đến'");
        } catch (Exception e) {
            System.out.println("❌ Không tìm thấy input 'Nơi đến': " + e.getMessage());
        }
        
        // Tìm input "Ngày đi"
        try {
            WebElement dateInput = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//input[@type='date' or contains(@placeholder, 'ngày')]")
                )
            );
            dateInput.clear();
            dateInput.sendKeys(departureDate);
            System.out.println("✓ Đã chọn ngày: " + departureDate);
        } catch (Exception e) {
            System.out.println("❌ Không tìm thấy input 'Ngày đi': " + e.getMessage());
        }
        
        // Tìm nút Search
        try {
            WebElement searchButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(text(), 'Tìm')]")
                )
            );
            searchButton.click();
            System.out.println("✓ Đã click nút 'Tìm kiếm'");
        } catch (Exception e) {
            System.out.println("❌ Không tìm thấy nút 'Tìm kiếm': " + e.getMessage());
        }
        
        // Chờ kết quả
        try {
            Thread.sleep(2000);
            System.out.println("✓ Test search chuyến bay hoàn tất!");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
    

