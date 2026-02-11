package com.example.tests;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.time.Duration;

//Khai bao class
public class VietjetAirlineTest extends BaseTest {
   // method
    @Test
   //method ten
   public void testVietJetHomepageLoad() {
       //B1 mo website
       driver.get("https://www.vietjetair.com/");
       //B2 cho den khi phan tu xuat hien 
       WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
         WebElement bookingSection = wait.until(
              ExpectedConditions.visibilityOfElementLocated(By.id("booking-flight-form"))
         );
           
   } 
}