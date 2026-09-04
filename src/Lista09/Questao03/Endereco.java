package Lista09.Questao03;

public class Endereco {
    private String rua;
    private String numero;
    private String cidade;
    private String estado;
    private String cep;
    private String complemento;
    private String bairro;

    public Endereco(String numero, String rua, String cidade, String estado, String cep, String complemento, String bairro) {
        this.numero = numero;
        this.rua = rua;
        this.cidade = cidade;
        this.estado = estado;
        this.cep = cep;
        this.complemento = complemento;
        this.bairro = bairro;
    }

    public void mostrarEndereco() {
        IO.print("Rua: " + rua + "\n");
        IO.print("Numero: " + numero + "\n");
        IO.print("Cidade: " + cidade + "\n");
        IO.print("Estado: " + estado + "\n");
        IO.print("CEP: " + cep + "\n");
        IO.print("Complemento: " + complemento + "\n");
        IO.print("Bairro: " + bairro + "\n\n");
    }
}
