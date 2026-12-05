package Lista14.Questao01.Classes;
import Lista14.Questao01.Classes.*;
public class Livro {

    private Autor autor;
    private Editora editora;
    private String ISBN;
    private String titulo;
    private String anoEdicao;

    public Livro(Autor autor, Editora editora, String ISBN, String titulo, String anoEdicao) {
        this.autor = autor;
        this.editora = editora;
        this.ISBN = ISBN;
        this.titulo = titulo;
        this.anoEdicao = anoEdicao;
    }

    public Editora getEditora() {
        return editora;
    }

    public Autor getAutor() {
        return autor;
    }

    public String getISBN() {
        return ISBN;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAnoEdicao() {
        return anoEdicao;
    }
}
