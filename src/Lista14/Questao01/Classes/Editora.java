package Lista14.Questao01.Classes;

public class Editora {
    private final String codigo;
    private final String nome;
    private final String paisOrigem;
    private final String anoFundacao;

    public Editora(String codigo, String nome, String paisOrigem, String anoFundacao) {
        this.codigo = codigo;
        this.nome = nome;
        this.paisOrigem = paisOrigem;
        this.anoFundacao = anoFundacao;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public String getAnoFundacao() {
        return anoFundacao;
    }

    public String getPaisOrigem() {
        return paisOrigem;
    }
}
