package com.bananatrace.modern;
import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ModernApplicationTest {
  @LocalServerPort int port;
  @Autowired TestRestTemplate client;
  @Test void identifiesModernServiceAndExposesHealth() {
    assertThat(client.getForObject("http://localhost:" + port + "/api/identity", String.class)).contains("modern-api");
    assertThat(client.getForObject("http://localhost:" + port + "/actuator/health", String.class)).contains("UP");
  }
}
