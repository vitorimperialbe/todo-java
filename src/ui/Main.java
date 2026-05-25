package ui;

import model.Tarefa;
import service.TarefaService;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    private static TarefaService service = new TarefaService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════╗");
        System.out.println("║     GERENCIADOR DE TAREFAS  ║");
        System.out.println("╚════════════════════════════╝");

        int opcao = -1;
        while (opcao != 0) {
            exibirMenu();
            opcao = lerInt("Escolha uma opção: ");
            switch (opcao) {
                case 1 -> criarTarefa();
                case 2 -> listarTarefas();
                case 3 -> atualizarTarefa();
                case 4 -> concluirTarefa();
                case 5 -> deletarTarefa();
                case 0 -> System.out.println("\nAté logo!");
                default -> System.out.println("Opção inválida. Tente novamente.\n");
            }
        }
    }

    private static void exibirMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Criar tarefa");
        System.out.println("2. Listar tarefas");
        System.out.println("3. Atualizar tarefa");
        System.out.println("4. Concluir tarefa");
        System.out.println("5. Deletar tarefa");
        System.out.println("0. Sair");
    }

    private static void criarTarefa() {
        System.out.println("\n-- Criar Tarefa --");
        System.out.print("Título: ");
        String titulo = scanner.nextLine();
        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();
        try {
            Tarefa tarefa = service.criar(titulo, descricao);
            System.out.println("✔ Tarefa criada com sucesso! ID: " + tarefa.getId());
        } catch (IllegalArgumentException e) {
            System.out.println("✘ Erro: " + e.getMessage());
        }
    }

    private static void listarTarefas() {
        System.out.println("\n-- Lista de Tarefas --");
        List<Tarefa> tarefas = service.listarTodas();
        if (tarefas.isEmpty()) {
            System.out.println("Nenhuma tarefa cadastrada.");
        } else {
            tarefas.forEach(System.out::println);
        }
    }

    private static void atualizarTarefa() {
        System.out.println("\n-- Atualizar Tarefa --");
        int id = lerInt("ID da tarefa: ");
        System.out.print("Novo título: ");
        String titulo = scanner.nextLine();
        System.out.print("Nova descrição: ");
        String descricao = scanner.nextLine();
        try {
            boolean sucesso = service.atualizar(id, titulo, descricao);
            System.out.println(sucesso ? "✔ Tarefa atualizada!" : "✘ Tarefa não encontrada.");
        } catch (IllegalArgumentException e) {
            System.out.println("✘ Erro: " + e.getMessage());
        }
    }

    private static void concluirTarefa() {
        System.out.println("\n-- Concluir Tarefa --");
        int id = lerInt("ID da tarefa: ");
        boolean sucesso = service.concluir(id);
        System.out.println(sucesso ? "✔ Tarefa marcada como concluída!" : "✘ Tarefa não encontrada.");
    }

    private static void deletarTarefa() {
        System.out.println("\n-- Deletar Tarefa --");
        int id = lerInt("ID da tarefa: ");
        boolean sucesso = service.deletar(id);
        System.out.println(sucesso ? "✔ Tarefa deletada!" : "✘ Tarefa não encontrada.");
    }

    private static int lerInt(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                int valor = Integer.parseInt(scanner.nextLine().trim());
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("✘ Digite um número válido.");
            }
        }
    }
}
