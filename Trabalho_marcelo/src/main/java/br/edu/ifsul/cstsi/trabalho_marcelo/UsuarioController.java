package br.edu.ifsul.cstsi.trabalho_marcelo;

import br.edu.ifsul.cstsi.trabalho_marcelo.Ingresso.IngressoController;
import br.edu.ifsul.cstsi.trabalho_marcelo.Sessao.SessaoController;

import java.util.Scanner;

public class UsuarioController {
    private static final Scanner input = new Scanner(System.in);

    public static void main(String[] args) {


    int opcao;
		do {
        System.out.print("\n-------  Home -------");
        System.out.print("\n1. Manter Sessão \n2. Manter Ingresso \nopção (Zero p/sair):");
        opcao = input.nextInt();
        input.nextLine();
        switch (opcao) {
            case 1 -> SessaoController.main(null);
            case 2 -> IngressoController.main(null);
            default -> {
                if (opcao != 0) System.out.println("Opção inválida.");
            }
        }
    } while(opcao != 0) ;
		System.out.println("\n\n!!!!!!!! Fim da aplicação !!!!!!!!");
		input.close(); //libera o recurso
}
}