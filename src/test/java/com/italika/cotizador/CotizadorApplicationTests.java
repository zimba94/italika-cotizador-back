package com.italika.cotizador;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(
        classes = CotizadorApplication.class,
        webEnvironment = SpringBootTest.WebEnvironment.NONE,
        properties = {
                // Evita que Spring intente crear el DataSource real en los tests
                "spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration"
        }
)
class CotizadorApplicationTests {

    @Test
    void contextLoads() {
        // Si el contexto arranca sin BD, el test pasa.
    }
}