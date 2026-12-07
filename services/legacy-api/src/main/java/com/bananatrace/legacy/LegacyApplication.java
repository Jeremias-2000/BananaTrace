package com.bananatrace.legacy;

import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class LegacyApplication {
  public static void main(String[] args) { SpringApplication.run(LegacyApplication.class, args); }

  @RestController
  static class IdentityController {
    @Value("${app.version:dev}") String version;
    @GetMapping("/api/identity") Map<String, String> identity() {
      Map<String, String> result = new LinkedHashMap<>();
      result.put("service", "legacy-api"); result.put("version", version);
      result.put("javaVersion", System.getProperty("java.version")); return result;
    }
  }
}
