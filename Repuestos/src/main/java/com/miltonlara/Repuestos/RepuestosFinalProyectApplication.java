package com.miltonlara.Repuestos;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RepuestosFinalProyectApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(RepuestosFinalProyectApplication.class, args);
    }

    @Override
    public void run(String... args) {
        System.out.println("API RepuestosFinalProyect funcionando correctamente");
    }
}
