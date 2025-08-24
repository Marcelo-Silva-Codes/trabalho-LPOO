package br.edu.ifsul.cstsi.trabalho_marcelo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TrabalhoMarceloApplication {

    public static void main(String[] args) {

        SpringApplication.run(TrabalhoMarceloApplication.class, args);
        UsuarioController.main(null);

    }

}
