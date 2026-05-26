public class ProgramaAssociacao {

    public static void main(String[] args) {

        Autor autor = new Autor();
        autor.setNome("Machado de Assis");

        Capitulo cap1 = new Capitulo();
        cap1.setTitulo("Capítulo 1 - O começo");

        Capitulo cap2 = new Capitulo();
        cap2.setTitulo("Capítulo 2 - O desenvolvimento");

        Livro livro = new Livro();
        livro.setTitulo("Dom Casmurro");
        livro.setAutor(autor);

        livro.adicionarCapitulo(cap1);
        livro.adicionarCapitulo(cap2);

        Biblioteca biblioteca = new Biblioteca();
        biblioteca.setNome("Biblioteca Central");

        biblioteca.adicionarLivro(livro);

        biblioteca.mostrarLivros();
    }
}