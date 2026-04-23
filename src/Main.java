import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();
        Biblioteca.carregarLivrosIniciais(biblioteca);

        while (true) {
            System.out.println("[1] - Listar livros");
            System.out.println("[2] - Emprestar livros");
            System.out.println("[3] - Devolver livros");
            System.out.println("[4] - Cadastrar livros");
            System.out.println("[0] - Sair");

            int opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    biblioteca.listarLivros();
                    break;

                case 2:
                    System.out.print("Digite o código do livro: ");
                    int codigoEmprestar = sc.nextInt();
                    biblioteca.emprestarLivro(codigoEmprestar);
                    break;

                case 3:
                    System.out.print("Digite o código do livro: ");
                    int codigoDevolver = sc.nextInt();
                    biblioteca.devolverLivro(codigoDevolver);
                    break;

                case 4:
                    sc.nextLine();

                    System.out.print("Título: ");
                    String titulo = sc.nextLine();

                    System.out.print("Autor: ");
                    String autor = sc.nextLine();

                    System.out.print("Código: ");
                    int codigo = sc.nextInt();

                    Livro livro = new Livro(titulo, autor, codigo);
                    biblioteca.adicionarLivro(livro);
                    break;

                case 0:
                    System.out.println("Saindo do Sistema...");
                    return;

                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
}