import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

    private String nome;
    private List<Livro> livros = new ArrayList<>();

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void adicionarLivro(Livro livro) {
        livros.add(livro);
    }

    public void mostrarLivros() {

        System.out.println("Biblioteca: " + nome);
        System.out.println("Livros cadastrados:");

        for (Livro l : livros) {
            System.out.println("-------------------");
            l.mostrarDetalhes();
        }
    }
}