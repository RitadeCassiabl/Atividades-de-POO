package Lista15.Questao02;
import Lista15.Questao02.Exceptions.*;

public class PagamentoPix extends Pagamento {

    public PagamentoPix(String codigoTransacao, double valorCompra, String dataPagamento) {
        super(codigoTransacao, valorCompra, dataPagamento);
    }

    public double calcularValorFinal() {
        double valorCompra = super.getValorCompra();

        if (valorCompra > 0) {
            if (valorCompra <= 500) {
                return valorCompra - (valorCompra * 0.03);
            } else {
                return valorCompra - (valorCompra * 0.05);
            }
        } else {
            throw new ValorInvalidoException("O valor da compra é inválido");
        }
    }
}
