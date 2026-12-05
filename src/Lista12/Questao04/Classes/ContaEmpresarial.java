package Lista12.Questao04.Classes;
import Lista12.Questao04.Interfaces.*;
public class ContaEmpresarial extends Conta implements PossuiLimite, CobraTarifa{

    public ContaEmpresarial(String numero, String agencia, String nomeCliente, float saldo) {
        super(numero, agencia, nomeCliente, saldo);
    }

    @Override
    void debitar(double valor) {
        super.setSaldo((saldoDisponivel() + (getLimite() - calcularTarifa(valor))) - valor);
    }

    @Override
    void atualizar() {
        super.setSaldo(super.getSaldo());
    }

    @Override
    public double calcularTarifa(double valor) {
        return valor * 0.005;
    }

    @Override
    public double getLimite() {
        return super.getSaldo() * 0.5;
    }

    @Override
    public double saldoDisponivel() {
        return super.getSaldo();
    }
}
