package br.edu.ifsul.cstsi.trabalho_marcelo.Ingresso;

import org.springframework.stereotype.Controller;

@Controller
public class IngressoController {

    private IngressoRepository ingressoRepository; //tem que ser global

    public IngressoController(IngressoRepository ingressoRepository){
        this.ingressoRepository = ingressoRepository;
    }

    public static void main(String[] args) {

    }
}
