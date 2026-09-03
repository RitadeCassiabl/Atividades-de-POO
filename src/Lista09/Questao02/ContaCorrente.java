package Lista09.Questao02;

public class ContaCorrente extends Conta {

    public ContaCorrente(String cpf, String numeroDaConta, float taxa, String banco) {
        super(cpf, numeroDaConta, taxa, banco);
    }

    public boolean sacar(float valor) {
        float novoSaldo;
        float taxa = valor + 0.30f;
        boolean sacar = false;
        if (taxa <= super.getSaldo() && taxa > 0) {
            novoSaldo = super.getSaldo() - taxa;
            super.setSaldo(novoSaldo);
            sacar = true;
        }
        return sacar;
    }
}
