package com.bananatrace.legacy;
import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.web.server.LocalServerPort;
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class LegacyApplicationTest {
  @LocalServerPort int port;
  @Autowired TestRestTemplate client;
  @Test void identifiesLegacyServiceAndExposesHealth() {
    assertThat(client.getForObject("http://localhost:" + port + "/api/identity", String.class)).contains("legacy-api");
    assertThat(client.getForObject("http://localhost:" + port + "/actuator/health", String.class)).contains("UP");
  }
}
