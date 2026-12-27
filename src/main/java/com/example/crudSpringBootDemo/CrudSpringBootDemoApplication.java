package com.example.crudSpringBootDemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.boot.web.server.context.WebServerApplicationContext;
import org.springframework.context.event.EventListener;

import javax.sql.DataSource;
import java.sql.Connection;
import java.util.Objects;

@SpringBootApplication
public class CrudSpringBootDemoApplication {

    @Autowired
    private DataSource dataSource;

    @Autowired
    private WebServerApplicationContext webServerApplicationContext;

    public static void main(String[] args) {
        SpringApplication.run(CrudSpringBootDemoApplication.class, args);
    }

    @EventListener(ApplicationReadyEvent.class)
    public void onApplicationReady() {
        int port = Objects.requireNonNull(webServerApplicationContext.getWebServer()).getPort();
        System.out.println("<=============Server Started At Port: " + port + "=================>");
        try (Connection connection = dataSource.getConnection()) {
            if (connection.isValid(2)) {
                System.out.println("<================Database Connected Successfully!===================>");
            } else {
                System.err.println("<======Database Connection Failed=======>");
            }
        }
		catch(Exception e){
			System.out.println("Error===>"+e.getMessage());
		}
    }
}
