package Lista12.Questao04.Classes;

import Lista12.Questao04.Interfaces.*;

public class ContaInvestimento extends Conta implements Remuneravel, Tributavel {

    public ContaInvestimento(String numero, String agencia, String nomeCliente, float saldo) {
        super(numero, agencia, nomeCliente, saldo);
    }

    @Override
    void debitar(double valor) {
        super.setSaldo(super.getSaldo() - valor);
    }

    @Override
    void atualizar() {
        super.setSaldo(super.getSaldo() + (renderJuros() - calcularImpostos()));
    }

    @Override
    public double renderJuros() {
        return super.getSaldo() * 0.01;
    }

    @Override
    public double calcularImpostos() {
        return super.getSaldo() * 0.15;
    }
}
