package Lista15.Questao02;
import java.util.*;

abstract public class Pagamento {
    private String codigoTransacao;
    private double valorCompra;
    private String dataPagamento;

    Scanner scan = new Scanner(System.in);

    public Pagamento(String codigoTransacao, double valorCompra, String dataPagamento) {
        this.codigoTransacao = codigoTransacao;
        this.valorCompra = valorCompra;
        this.dataPagamento = dataPagamento;
    }

    public String getCodigoTransacao() {
        return codigoTransacao;
    }

    public void setCodigoTransacao(String codigoTransacao) {
        this.codigoTransacao = codigoTransacao;
    }

    public double getValorCompra() {
        return valorCompra;
    }

    public void setValorCompra(double valorCompra) {
        this.valorCompra = valorCompra;
    }

    public String getDataPagamento() {
        return dataPagamento;
    }

    public void setDataPagamento(String dataPagamento) {
        this.dataPagamento = dataPagamento;
    }

    abstract public double calcularValorFinal();
}
