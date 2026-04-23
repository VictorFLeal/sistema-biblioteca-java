public class Livro {
    String titulo;
    String autor;
    int codigo;
    boolean disponivel;

    public Livro(String titulo, String autor, int codigo) {
        this.titulo = titulo;
        this.autor = autor;
        this.codigo = codigo;
        this.disponivel = true;
    }

    public void exibirDados() {
        System.out.println("Código: " + codigo);
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
        System.out.println("Disponível: " + (disponivel ? "Sim" : "Não"));
    }

    public void emprestar() {
        if (disponivel) {
            disponivel = false;
            System.out.println("Emprestado com sucesso!");
        }
        else {
            System.out.println("Já emprestado!");
        }
    }

    public void devolver() {
        if (!disponivel) {
            disponivel = true;
            System.out.println("Devolvido com sucesso");
        }
        else {
            System.out.println("Já está disponível!");
        }
    }
}
