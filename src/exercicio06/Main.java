package exercicio06;

import java.util.*;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int opcao;

        do {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1 - Sistema de usuários");
            System.out.println("2 - Simulador de navegador");
            System.out.println("3 - Exercícios com Streams");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {

                case 1:
                    sistemaUsuarios();
                    break;

                case 2:
                    simuladorNavegador();
                    break;

                case 3:
                    exerciciosStreams();
                    break;

                case 0:
                    System.out.println("Programa finalizado!");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        scanner.close();
    }

    // =========================================
    // EXERCÍCIO 4 - SISTEMA DE USUÁRIOS
    // =========================================

    static Set<Usuario> usuarios = new LinkedHashSet<>();

    public static void sistemaUsuarios() {

        int opcao;

        do {
            System.out.println("\n===== SISTEMA DE USUÁRIOS =====");
            System.out.println("1 - Cadastrar usuário");
            System.out.println("2 - Listar usuários");
            System.out.println("3 - Remover usuário");
            System.out.println("0 - Voltar ao menu principal");
            System.out.print("Escolha: ");

            opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {

                case 1:
                    cadastrarUsuario();
                    break;

                case 2:
                    listarUsuarios();
                    break;

                case 3:
                    removerUsuario();
                    break;

                case 0:
                    System.out.println("Voltando ao menu...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    public static void cadastrarUsuario() {

        System.out.println("\n===== CADASTRAR USUÁRIO =====");

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("E-mail: ");
        String email = scanner.nextLine();

        System.out.print("Senha: ");
        String senha = scanner.nextLine();

        Usuario usuario = new Usuario(nome, email, senha);

        if (usuarios.add(usuario)) {
            System.out.println("Usuário cadastrado com sucesso!");
        } else {
            System.out.println("Já existe um usuário com esse e-mail!");
        }
    }

    public static void listarUsuarios() {

        System.out.println("\n===== USUÁRIOS CADASTRADOS =====");

        if (usuarios.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
            return;
        }

        for (Usuario usuario : usuarios) {
            System.out.println(usuario);
        }
    }

    public static void removerUsuario() {

        System.out.println("\n===== REMOVER USUÁRIO =====");

        System.out.print("Digite o e-mail do usuário: ");
        String email = scanner.nextLine();

        boolean removido = usuarios.removeIf(
                usuario -> usuario.getEmail().equalsIgnoreCase(email.trim())
        );

        if (removido) {
            System.out.println("Usuário removido com sucesso!");
        } else {
            System.out.println("Usuário não encontrado!");
        }
    }

    // Classe Usuario

    static class Usuario {

        private String nome;
        private String email;
        private String senha;

        public Usuario(String nome, String email, String senha) {
            this.nome = nome;
            this.email = email.trim().toLowerCase();
            this.senha = senha;
        }

        public String getEmail() {
            return email;
        }

        @Override
        public boolean equals(Object objeto) {

            if (this == objeto) {
                return true;
            }

            if (!(objeto instanceof Usuario outro)) {
                return false;
            }

            return Objects.equals(email, outro.email);
        }

        @Override
        public int hashCode() {
            return Objects.hash(email);
        }

        @Override
        public String toString() {
            return "Nome: " + nome +
                    " | E-mail: " + email;
        }
    }

    // =========================================
    // EXERCÍCIO 5 - SIMULADOR DE NAVEGADOR
    // =========================================

    static Deque<String> historico = new ArrayDeque<>();

    public static void simuladorNavegador() {

        int opcao;

        do {
            System.out.println("\n===== SIMULADOR DE NAVEGADOR =====");
            System.out.println("1 - Visitar nova página");
            System.out.println("2 - Voltar à página anterior");
            System.out.println("3 - Exibir página atual");
            System.out.println("0 - Voltar ao menu principal");
            System.out.print("Escolha: ");

            opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {

                case 1:
                    visitarPagina();
                    break;

                case 2:
                    voltarPagina();
                    break;

                case 3:
                    exibirPaginaAtual();
                    break;

                case 0:
                    System.out.println("Voltando ao menu...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    public static void visitarPagina() {

        System.out.print("\nDigite o título da página: ");
        String pagina = scanner.nextLine();

        if (pagina.isBlank()) {
            System.out.println("O título não pode ficar vazio!");
            return;
        }

        historico.push(pagina);

        System.out.println("Página visitada: " + pagina);
    }

    public static void voltarPagina() {

        if (historico.size() <= 1) {
            System.out.println("Não existe uma página anterior!");
            return;
        }

        historico.pop();

        System.out.println("Voltando para a página anterior...");

        exibirPaginaAtual();
    }

    public static void exibirPaginaAtual() {

        if (historico.isEmpty()) {
            System.out.println("Nenhuma página foi visitada.");
        } else {
            System.out.println("Página atual: " + historico.peek());
        }
    }

    // =========================================
    // EXERCÍCIO 6 - STREAMS
    // =========================================

    public static void exerciciosStreams() {

        int opcao;

        do {
            System.out.println("\n===== EXERCÍCIOS COM STREAMS =====");
            System.out.println("1 - Remover números negativos");
            System.out.println("2 - Exibir Strings que começam com P");
            System.out.println("3 - Exibir palavras únicas");
            System.out.println("0 - Voltar ao menu principal");
            System.out.print("Escolha: ");

            opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {

                case 1:
                    removerNumerosNegativos();
                    break;

                case 2:
                    filtrarNomes();
                    break;

                case 3:
                    palavrasUnicas();
                    break;

                case 0:
                    System.out.println("Voltando ao menu...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    // 6.1 - Remover números menores que zero

    public static void removerNumerosNegativos() {

        System.out.println("\nDigite os números separados por espaço:");
        String entrada = scanner.nextLine();

        try {

            List<Integer> numeros = Arrays.stream(entrada.trim().split("\\s+"))
                    .map(Integer::parseInt)
                    .toList();

            List<Integer> positivos = numeros.stream()
                    .filter(numero -> numero >= 0)
                    .toList();

            System.out.println("Lista original: " + numeros);
            System.out.println("Lista sem negativos: " + positivos);

        } catch (NumberFormatException e) {
            System.out.println("Digite apenas números inteiros!");
        }
    }

    // 6.2 - Exibir Strings que começam com P

    public static void filtrarNomes() {

        System.out.println("\nDigite os nomes separados por vírgula:");
        String entrada = scanner.nextLine();

        List<String> nomes = Arrays.stream(entrada.split(","))
                .map(String::trim)
                .filter(nome -> !nome.isEmpty())
                .toList();

        List<String> nomesComP = nomes.stream()
                .filter(nome -> nome.toUpperCase().startsWith("P"))
                .toList();

        System.out.println("Nomes que começam com P: " + nomesComP);
    }

    // 6.3 - Exibir palavras únicas

    public static void palavrasUnicas() {

        System.out.println("\nDigite um parágrafo:");
        String texto = scanner.nextLine();

        Set<String> palavras = Arrays.stream(
                        texto.toLowerCase().split("[^\\p{L}\\p{N}]+")
                )
                .filter(palavra -> !palavra.isBlank())
                .collect(
                        java.util.stream.Collectors.toCollection(LinkedHashSet::new)
                );

        System.out.println("Palavras únicas:");
        System.out.println(palavras);
    }
}

