import java.util.ArrayList;

public class Biblioteca {
    ArrayList<Livro> livros = new ArrayList<>();

    public static void carregarLivrosIniciais(Biblioteca biblioteca) {
        biblioteca.adicionarLivro(new Livro("Aranha Humana", "Stan Lee", 1));
        biblioteca.adicionarLivro(new Livro("Harry Potter e o Cálice de Café", "Dev J. Rowling", 2));
        biblioteca.adicionarLivro(new Livro("O Retorno do Deploy Quebrado", "Dev Anônimo", 3));
        biblioteca.adicionarLivro(new Livro("Banco de Dados: Agora Vai", "DBA Esperançoso", 4));
        biblioteca.adicionarLivro(new Livro("O Último Commit", "Dev Cansado", 5));
        biblioteca.adicionarLivro(new Livro("O Código Perdido", "Linus Torvalds", 6));
    }

    public void adicionarLivro(Livro livro) {
        livros.add(livro);
    }

    public void listarLivros() {
        for (Livro livro : livros) {
            livro.exibirDados();
            System.out.println("-------------------");
        }
    }

    public Livro buscarLivroPorCodigo(int codigo) {
        for (Livro livro : livros) {

            if (livro.codigo == codigo) {
                return livro;
            }
        }
        return null;
    }

    public void emprestarLivro(int codigo) {
        Livro livro = buscarLivroPorCodigo(codigo);

        if (livro != null) {
            livro.emprestar();
        }
        else {
            System.out.println("Livro não encontrado");
        }
    }

    public void devolverLivro(int codigo) {
        Livro livro = buscarLivroPorCodigo(codigo);

        if (livro != null) {
            livro.devolver();
        }
        else {
            System.out.println("Livro não encontrado");
        }
    }

}