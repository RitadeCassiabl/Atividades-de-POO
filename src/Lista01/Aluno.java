package Lista01;

public class Aluno {

    private String nome;
    private float matricula;
    private float nota1;
    private float nota2;
    private float media = 0;

    public Aluno(String nome, float matricula, float nota1, float nota2, float media) {
        this.nome = nome;
        this.matricula = matricula;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.media = media;
    }

    public String getNome() {
        return nome;
    }

    public float getMatricula() {
        return matricula;
    }

    public float getNota1() {
        return nota1;
    }

    public float getNota2() {
        return nota2;
    }

    public float getMedia() {
        return media;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setMatricula(float matricula) {
        this.matricula = matricula;
    }

    public void setNota1(float nota1) {
        this.nota1 = nota1;
    }

    public void setNota2(float nota2) {
        this.nota2 = nota2;
    }

    public void setMedia(float media) {
        this.media = media;
    }
}
