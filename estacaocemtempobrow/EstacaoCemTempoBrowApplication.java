package br.unipar.programacaoweb.estacaocemtempobrow;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EstacaoCemTempoBrowApplication {

    public static void main(String[] args)
    {

        SpringApplication.run(EstacaoCemTempoBrowApplication.class, args);
        System.out.println("Acesse: http://localhost:8080\nSwagger UI: http://localhost:8080/swagger-ui.html \nLogin: http://localhost:8080/auth/login");

    }

}
