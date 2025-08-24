package br.edu.ifsul.cstsi.trabalho_marcelo.Sessao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

@Controller
public class SessaoController {

    private static final Scanner input = new Scanner(System.in);

    private static SessaoRepository repository;

    public SessaoController(SessaoRepository repository) {
        SessaoController.repository = repository;
    }

    public static void main(String[] args) {

        int opcao;
        do {
            System.out.print("\n\"-------  MENU Curso -------\"");
            System.out.print(
                    """
                            
                            1. Inserir nova Sessão
                            2. Atualizar uma Sessão
                            3. Excluir uma Sessão
                            4. Listar todas as Sessões
                            5. Buscar Sessão pelo código
                            6. Buscar Sessão pela Data_Hora
                            Opção (Zero p/sair):\s""");
            opcao = input.nextInt();
            input.nextLine();
            switch (opcao) {
                case 1 -> inserir();
                case 2 -> atualizar();
                case 3 -> excluir();
                case 4 -> selectTodos();
                case 5 -> selectUsuarioById();
                case 6 -> selectUsurioByDataHora();
                default -> {
                    if (opcao != 0) System.out.println("Opção inválida.");
                }
            }
        } while (opcao != 0);
    }

    //opção 1
    private static void inserir() {
        Sessao sessao = new Sessao();
        System.out.println("\n++++++ Cadastrar uma nova Sessão ++++++");
        System.out.print("Digite a data da Sessão: ");
        String data = input.nextLine();
        sessao.setDataHora(LocalDateTime.parse(data));
        System.out.print("\nDigite o valor inteiro do ingresso: ");
        String VI = input.nextLine().trim();
        BigDecimal valorInteira = new BigDecimal(VI.replace(",", "."));
        sessao.setValorInteira(valorInteira);
        System.out.print("\nDigite o valor meio do ingresso: ");
        String VM = input.nextLine().trim();
        BigDecimal valorMeia = new BigDecimal(VM.replace(",", "."));
        sessao.setValorMeia(valorMeia);
        if (repository != null) {
            System.out.println("Sessão salva com sucesso:\n" + repository.save(sessao));
        } else {
            System.out.println("Erro: repository não foi injetado corretamente.");
        }
    }

    //opção 2
    private static void atualizar() {
        System.out.println("\n++++++ Alterar uma Sessão ++++++");
        Sessao sessao;
        int opcao = 0;
        do {
            System.out.print("\nDigite o código da Sessão (Zero p/sair): ");
            long codigo = input.nextLong();
            input.nextLine();
            if (codigo == 0) {
                opcao = 0;
            } else {
                sessao = repository.getSessãoById(codigo);
                if (sessao == null) {
                    System.out.println("Código inválido.");
                } else {
                    System.out.println("Data_Hora: " + sessao.getDataHora());
                    System.out.print("Alterar? (0-sim/1-não) ");
                    if (input.nextInt() == 0) {
                        input.nextLine();
                        System.out.println("Digite a nova data_hora: ");
                        sessao.setDataHora(LocalDateTime.parse(input.nextLine()));
                    }
                    System.out.println("Valor ingresso inteiro: " + sessao.getValorInteira());
                    System.out.print("Alterar? (0-sim/1-não) ");
                    if (input.nextInt() == 0) {
                        input.nextLine();
                        System.out.print("Digite o novo valor do ingresso inteiro: ");
                        String VI = input.nextLine().trim();
                        BigDecimal valorInteira = new BigDecimal(VI.replace(",", "."));                               // consome o \n que sobrou
                        sessao.setValorInteira(valorInteira);
                    }
                    System.out.println("Valor meia: " + sessao.getValorMeia());
                    System.out.print("Alterar? (0-sim/1-não) ");
                    if (input.nextInt() == 0) {
                        input.nextLine();
                        System.out.print("Digite o novo valor meia: ");
                        String VM = input.nextLine().trim();
                        BigDecimal valorMeia = new BigDecimal(VM.replace(",", "."));
                        sessao.setValorMeia(valorMeia);
                    }
                    System.out.println("Sessão atualizada com sucesso. " + repository.save(sessao));
                    opcao = 1;
                }
            }
        } while (opcao != 0);
    }

    //    //opção 3
    private static void excluir() {
        System.out.println("\n++++++ Excluir uma Sessão ++++++");
        Sessao sessao;
        int opcao = 0;
        do {
            System.out.print("\nDigite o código da Sessão (Zero p/sair): ");
            long codigo = input.nextLong();
            input.nextLine();
            if (codigo == 0) {
                opcao = 0;
            } else if (codigo > 0) {
                sessao = repository.getSessãoById(codigo);
                if (sessao == null) {
                    System.out.println("Código inválido.");
                } else {
                    System.out.println(sessao);
                    System.out.print("Excluir esta Sessão? (0-sim/1-não) ");
                    if (input.nextInt() == 0) {
                        input.nextLine();
                        System.out.print("Tem certeza disso? (0-sim/1-não) ");
                        input.nextLine();
                        repository.delete(sessao);
                        System.out.println("Sessão excluída com sucesso:" + sessao);
                    }

                }
            } else {
                System.out.println("Digite um código válido!!!");
            }
        } while (opcao != 0);
    }

    //opção 4
    private static void selectTodos() {
        System.out.println("\nLista de Sessões cadastrados no banco de dados:\n" + repository.findAll());
    }

    //    //opção 5
    private static void selectUsuarioById() {
        System.out.print("\nDigite o código do Curso: ");
        Sessao sessao = repository.getSessãoById(input.nextLong());
        input.nextLine();
        if (sessao != null) {
            System.out.println(sessao);
        } else {
            System.out.println("Código não localizado.");
        }
    }

    //opção 6
    private static void selectUsurioByDataHora() {
        System.out.print("Digite a Data_Hora da Sessão: ");
        String data = input.nextLine();
        System.out.println("Chave de pesquisa: " + data);
        List<Sessao> sessaoList = repository.getSessaosByDataHora(LocalDateTime.parse(data));
        if (sessaoList.isEmpty()) {
            System.out.println("Não há registros correspondentes para: " + data);
        } else {
            System.out.println(sessaoList);
        }
    }

}
