package co.ao.sigp.catequese;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

@SpringBootTest
@TestPropertySource(properties = {
    "spring.datasource.url=jdbc:mysql://localhost:3306/sigp_catequese_test",
    "spring.jpa.hibernate.ddl-auto=create-drop",
    "spring.flyway.enabled=false"
})
class CatequeseApplicationTests {

    @Test
    void contextLoads() {
        // Teste básico de carregamento do contexto Spring
    }
}
