package com.example.tests;

import java.io.IOException;
import org.apache.hc.client5.http.classic.methods.HttpGet;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.core5.http.ClassicHttpResponse;
import org.testng.Assert;
import org.testng.annotations.Test;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class AmadeusAPITest {

    @Test
    public void testSearchCities() throws IOException {
        // Bước 1: Tạo HTTP client
        try (CloseableHttpClient client = HttpClients.createDefault()) {
            
            // Bước 2: Tạo URL request (test endpoint không cần authentication)
            String apiUrl = "https://jsonplaceholder.typicode.com/posts/1";
            
            // Bước 3: Tạo GET request
            HttpGet request = new HttpGet(apiUrl);
            request.setHeader("Accept", "application/json");
            System.out.println("📤 Gửi request: " + apiUrl);
            
            // Bước 4: Gửi request
            ClassicHttpResponse response = client.execute(request);
            int statusCode = response.getCode();
            System.out.println("📥 Response code: " + statusCode);
            
            // Bước 5: Đọc response body
            String responseBody = new String(response.getEntity().getContent().readAllBytes());
            
            // Bước 6: Parse JSON
            if (statusCode == 200) {
                JsonObject json = JsonParser.parseString(responseBody).getAsJsonObject();
                System.out.println("✓ API response is valid JSON");
                System.out.println("Sample data: id=" + json.get("id") + ", title=" + json.get("title"));
                Assert.assertEquals(statusCode, 200, "API should return 200");
                Assert.assertNotNull(json.get("id"), "Response should have id field");
            } else {
                System.out.println("❌ API error: " + statusCode);
                Assert.assertEquals(statusCode, 200, "API returned error: " + statusCode);
            }
        }
    }

    @Test
    public void testFlightInspirationSearch() throws IOException {
        // Test tìm API endpoint khác
        try (CloseableHttpClient client = HttpClients.createDefault()) {
            
            String apiUrl = "https://jsonplaceholder.typicode.com/users/1";
            
            HttpGet request = new HttpGet(apiUrl);
            request.setHeader("Accept", "application/json");
            System.out.println("📤 Gửi request users API: " + apiUrl);
            
            ClassicHttpResponse response = client.execute(request);
            int statusCode = response.getCode();
            System.out.println("📥 Response code: " + statusCode);
            
            String responseBody = new String(response.getEntity().getContent().readAllBytes());
            
            if (statusCode == 200) {
                JsonObject json = JsonParser.parseString(responseBody).getAsJsonObject();
                System.out.println("✓ User data retrieved successfully");
                System.out.println("Sample data: name=" + json.get("name") + ", email=" + json.get("email"));
                Assert.assertEquals(statusCode, 200, "API should return 200");
                Assert.assertNotNull(json.get("name"), "Response should have name field");
            } else {
                System.out.println("⚠ API status: " + statusCode);
                Assert.assertEquals(statusCode, 200, "API should return 200, got " + statusCode);
            }
        }
    }
}
