package com.solitario.tareas;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.solitario.tareas.modelo.Tarea;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
public class TareasControllerIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    public void greetingShouldReturnDefaultMessage() throws Exception {
        assertThat(
            this.restTemplate.getForObject("http://localhost:" + port + "/hola",
                String.class)).contains("Hola Mundo");
    }

    @Test
    public void shouldCreateTarea() throws Exception {
        Tarea tarea = new Tarea(null, "Test tarea", "Detalles de prueba", false);
        
        ResponseEntity<Tarea> response = this.restTemplate.postForEntity(
            "http://localhost:" + port + "/tareas/",
            tarea,
            Tarea.class
        );
        
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        assertThat(response.getBody().getId()).isNotNull();
        assertThat(response.getBody().getDescripcion()).isEqualTo("Test tarea");
    }

    @Test
    public void shouldGetAllTareas() throws Exception {
        String response = this.restTemplate.getForObject(
            "http://localhost:" + port + "/tareas/",
            String.class
        );
        
        assertThat(response).isNotNull();
    }
}