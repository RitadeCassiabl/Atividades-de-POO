package Lista09.Questao02;

public class ContaPoupanca extends Conta {
    public ContaPoupanca(String cpf, String numeroDaConta, float taxa, String banco) {
        super(cpf, numeroDaConta, taxa, banco);
    }

    public void atualizarSaldo() {
        float novoSaldo = super.getSaldo() + super.getTaxa();
        super.setSaldo(novoSaldo);
    }
}
