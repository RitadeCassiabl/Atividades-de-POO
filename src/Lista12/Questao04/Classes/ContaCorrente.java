package Lista12.Questao04.Classes;

import Lista12.Questao04.Interfaces.*;

public class ContaCorrente extends Conta implements CobraTarifa, PossuiLimite, Tributavel {

    public ContaCorrente(String numero, String agencia, String nomeCliente, float saldo) {
        super(numero, agencia, nomeCliente, saldo);
    }

    public void debitar(double valor) {
        super.setSaldo((saldoDisponivel() + (getLimite() - calcularTarifa(valor))) - valor);
    }

    public void atualizar() {
        super.setSaldo(super.getSaldo() - calcularImpostos());
    }

    @Override
    public double calcularTarifa(double valor) {
        return valor * 0.01;
    }

    @Override
    public double getLimite() {
        return super.getSaldo() * 0.20;
    }

    @Override
    public double saldoDisponivel() {
        return super.getSaldo();
    }

    @Override
    public double calcularImpostos() {
        return super.getSaldo() * 0.01;
    }
}
