package feiralivre.controller;

import feiralivre.domain.Barraca;
import feiralivre.domain.TipoBarraca;
import feiralivre.service.BarracaService;
import feiralivre.service.TipoBarracaService;

import java.util.List;
import java.util.Scanner;

/**
 * Controlador de interface de linha de comando para o sistema de feira livre.
 *
 * <p>Aplica o princípio GRASP <b>Controller</b>: é o único ponto de entrada
 * da camada de apresentação; não contém regras de negócio, apenas coordena
 * leitura de entrada, delegação aos serviços e exibição de resultados.</p>
 */
public class FeiraCLIController {

    private final BarracaService barracaService;
    private final TipoBarracaService tipoBarracaService;
    private final Scanner scanner;

    /**
     * Cria o controlador injetando os serviços necessários.
     *
     * @param barracaService     serviço de barracas
     * @param tipoBarracaService serviço de tipos de barraca
     */
    public FeiraCLIController(BarracaService barracaService,
                              TipoBarracaService tipoBarracaService) {
        this.barracaService = barracaService;
        this.tipoBarracaService = tipoBarracaService;
        this.scanner = new Scanner(System.in);
    }

    /**
     * Inicia o loop principal do menu, aguardando opções do usuário até que
     * a opção 0 (Sair) seja selecionada.
     */
    public void iniciar() {
        int opcao;
        do {
            exibirMenu();
            opcao = lerInt("Opção");
            try {
                processarOpcao(opcao);
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("\n[ERRO] " + e.getMessage());
            }
        } while (opcao != 0);
        System.out.println("Encerrando o sistema. Até logo!");
    }

    /** Exibe o menu principal. */
    private void exibirMenu() {
        System.out.println("\n========== FEIRA LIVRE ==========");
        System.out.println("1. Cadastrar TipoBarraca");
        System.out.println("2. Listar TipoBarraca");
        System.out.println("3. Cadastrar Barraca");
        System.out.println("4. Listar Barraca");
        System.out.println("5. Buscar Barraca por ID");
        System.out.println("6. Buscar Barraca por termo");
        System.out.println("7. Atualizar Barraca");
        System.out.println("8. Excluir Barraca");
        System.out.println("9. Excluir TipoBarraca");
        System.out.println("0. Sair");
        System.out.println("=================================");
    }

    /**
     * Roteia a opção selecionada para o método correspondente.
     *
     * @param opcao opção lida do console
     */
    private void processarOpcao(int opcao) {
        switch (opcao) {
            case 1 -> cadastrarTipo();
            case 2 -> listarTipos();
            case 3 -> cadastrarBarraca();
            case 4 -> listarBarracas();
            case 5 -> buscarBarracaPorId();
            case 6 -> buscarBarracaPorTermo();
            case 7 -> atualizarBarraca();
            case 8 -> excluirBarraca();
            case 9 -> excluirTipo();
            case 0 -> { /* sair — tratado no loop */ }
            default -> System.out.println("Opção inválida. Tente novamente.");
        }
    }

    /** Fluxo de cadastro de TipoBarraca. */
    private void cadastrarTipo() {
        System.out.println("\n-- Cadastrar TipoBarraca --");
        String nome = lerTexto("Nome");
        String descricao = lerTexto("Descrição");
        TipoBarraca tipo = tipoBarracaService.criar(nome, descricao);
        System.out.println("TipoBarraca criado: " + tipo);
    }

    /** Fluxo de listagem de tipos de barraca. */
    private void listarTipos() {
        System.out.println("\n-- Tipos de Barraca --");
        List<TipoBarraca> tipos = tipoBarracaService.listar();
        if (tipos.isEmpty()) {
            System.out.println("Nenhum tipo cadastrado.");
        } else {
            tipos.forEach(System.out::println);
        }
    }

    /** Fluxo de cadastro de Barraca. */
    private void cadastrarBarraca() {
        System.out.println("\n-- Cadastrar Barraca --");
        listarTipos();
        String nome = lerTexto("Nome da barraca");
        String descricao = lerTexto("Descrição");
        Long tipoId = lerLong("ID do TipoBarraca");
        Barraca barraca = barracaService.criar(nome, descricao, tipoId);
        System.out.println("Barraca criada: " + barraca);
    }

    /** Fluxo de listagem de barracas. */
    private void listarBarracas() {
        System.out.println("\n-- Barracas --");
        List<Barraca> barracas = barracaService.listar();
        if (barracas.isEmpty()) {
            System.out.println("Nenhuma barraca cadastrada.");
        } else {
            barracas.forEach(System.out::println);
        }
    }

    /** Fluxo de busca de barraca por ID. */
    private void buscarBarracaPorId() {
        System.out.println("\n-- Buscar Barraca por ID --");
        Long id = lerLong("ID da barraca");
        Barraca barraca = barracaService.buscarPorId(id);
        System.out.println(barraca);
    }

    /** Fluxo de busca de barraca por termo. */
    private void buscarBarracaPorTermo() {
        System.out.println("\n-- Buscar Barraca por Termo --");
        String termo = lerTexto("Termo de busca");
        List<Barraca> resultado = barracaService.buscarPorTermo(termo);
        if (resultado.isEmpty()) {
            System.out.println("Nenhuma barraca encontrada para o termo: " + termo);
        } else {
            resultado.forEach(System.out::println);
        }
    }

    /** Fluxo de atualização de barraca. */
    private void atualizarBarraca() {
        System.out.println("\n-- Atualizar Barraca --");
        Long id = lerLong("ID da barraca a atualizar");

        System.out.println("Deixe em branco para manter o valor atual.");
        String novoNome = lerTextoOpcional("Novo nome");
        String novaDescricao = lerTextoOpcional("Nova descrição");
        String ativoStr = lerTextoOpcional("Ativo? (true/false)");
        String tipoIdStr = lerTextoOpcional("Novo ID do TipoBarraca");

        Boolean ativo = (ativoStr == null) ? null : Boolean.parseBoolean(ativoStr);
        Long novoTipoId = (tipoIdStr == null) ? null : Long.parseLong(tipoIdStr);

        Barraca atualizada = barracaService.atualizar(id, novoNome, novaDescricao, ativo, novoTipoId);
        System.out.println("Barraca atualizada: " + atualizada);
    }

    /** Fluxo de exclusão de barraca. */
    private void excluirBarraca() {
        System.out.println("\n-- Excluir Barraca --");
        Long id = lerLong("ID da barraca a excluir");
        barracaService.remover(id);
        System.out.println("Barraca com ID " + id + " removida com sucesso.");
    }

    /** Fluxo de exclusão de tipo de barraca. */
    private void excluirTipo() {
        System.out.println("\n-- Excluir TipoBarraca --");
        listarTipos();
        Long id = lerLong("ID do TipoBarraca a excluir");
        tipoBarracaService.remover(id, barracaService.listar());
        System.out.println("TipoBarraca com ID " + id + " removido com sucesso.");
    }

    /**
     * Lê uma linha de texto obrigatória do console.
     *
     * @param campo nome do campo exibido ao usuário
     * @return texto digitado (nunca nulo)
     */
    private String lerTexto(String campo) {
        System.out.print(campo + ": ");
        return scanner.nextLine().trim();
    }

    /**
     * Lê uma linha de texto opcional; retorna {@code null} se vazia.
     *
     * @param campo nome do campo exibido ao usuário
     * @return texto digitado ou {@code null} se vazio
     */
    private String lerTextoOpcional(String campo) {
        System.out.print(campo + " (Enter para manter): ");
        String valor = scanner.nextLine().trim();
        return valor.isEmpty() ? null : valor;
    }

    /**
     * Lê um inteiro do console, exibindo mensagem de erro em caso de entrada inválida.
     *
     * @param campo nome do campo exibido ao usuário
     * @return inteiro lido
     */
    private int lerInt(String campo) {
        System.out.print(campo + ": ");
        String linha = scanner.nextLine().trim();
        try {
            return Integer.parseInt(linha);
        } catch (NumberFormatException e) {
            System.out.println("[ERRO] Valor inválido. Esperado um número inteiro.");
            return -1;
        }
    }

    /**
     * Lê um Long do console.
     *
     * @param campo nome do campo exibido ao usuário
     * @return Long lido
     * @throws IllegalArgumentException se a entrada não for um número válido
     */
    private Long lerLong(String campo) {
        System.out.print(campo + ": ");
        String linha = scanner.nextLine().trim();
        try {
            return Long.parseLong(linha);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Valor inválido para '" + campo + "': esperado um número inteiro.");
        }
    }
}
