package Lista15.Questao02;
import Lista15.Questao02.Exceptions.*;

public class PagamentoCartao extends Pagamento {
    private int parcelas;

    public PagamentoCartao(String codigoTransacao, double valorCompra, String dataPagamento, int parcelas) {
        super(codigoTransacao, valorCompra, dataPagamento);
        this.parcelas = parcelas;
    }

    public int getParcelas() {
        return parcelas;
    }

    public void setParcelas(int parcelas) {
        this.parcelas = parcelas;
    }

    public double calcularValorFinal() {
        double valorCompra = super.getValorCompra();

        if (valorCompra > 0) {
            if (parcelas == 1) {
                return valorCompra;
            } else if (parcelas >= 2 && parcelas <= 6) {
                return valorCompra * 1.05;
            } else if (parcelas >= 7 && parcelas <= 12) {
                return valorCompra * 1.10;
            } else {
                throw new ValorInvalidoException("O valor de parcelas é inválido " + parcelas);
            }
        } else {
            throw new ValorInvalidoException("O valor da compra é inválido");
        }
    }
}
