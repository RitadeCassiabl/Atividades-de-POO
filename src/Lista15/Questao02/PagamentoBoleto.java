package Lista15.Questao02;
import Lista15.Questao02.Exceptions.*;

public class PagamentoBoleto extends Pagamento {
    private int diasVencimento;

    public PagamentoBoleto(String codigoTransacao, double valorCompra, String dataPagamento, int diasVencimento) {
        super(codigoTransacao, valorCompra, dataPagamento);
        this.diasVencimento = diasVencimento;
    }

    public int getDiasVencimento() {
        return diasVencimento;
    }

    public void setDiasVencimento(int diasVencimento) {
        this.diasVencimento = diasVencimento;
    }

    public double calcularValorFinal() {
        double valorCompra = super.getValorCompra();

        if (valorCompra > 0) {
            if (diasVencimento <= 5) {
                return valorCompra - (valorCompra * 0.02);
            } else if (diasVencimento <= 10) {
                return valorCompra;
            } else {
                return valorCompra * 1.02;
            }
        } else {
            throw new ValorInvalidoException("O valor da compra é inválido");
        }
    }
}
