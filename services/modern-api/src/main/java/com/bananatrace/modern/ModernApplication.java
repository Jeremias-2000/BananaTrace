package com.bananatrace.modern;

import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@SpringBootApplication
public class ModernApplication {
  public static void main(String[] args) { SpringApplication.run(ModernApplication.class, args); }
  @RestController static class IdentityController {
    @Value("${app.version:dev}") String version;
    @GetMapping("/api/identity") Map<String, String> identity() {
      Map<String, String> result = new LinkedHashMap<>(); result.put("service", "modern-api");
      result.put("version", version); result.put("javaVersion", System.getProperty("java.version")); return result;
    }
  }
  @Profile("lab") @RestController static class LabController {
    @PostMapping("/lab/memory-pressure") Map<String, Object> pressure(@RequestParam int megabytes, @RequestParam int seconds) throws InterruptedException {
      if (megabytes < 1 || megabytes > 128 || seconds < 1 || seconds > 60) throw new IllegalArgumentException("megabytes 1-128; seconds 1-60");
      byte[] held = new byte[megabytes * 1024 * 1024]; held[0] = 1; Thread.sleep(seconds * 1000L);
      return Map.of("released", true, "megabytes", megabytes, "seconds", seconds);
    }
  }
}
