package Lista09.Questao02;

import java.util.ArrayList;

public class Conta {
    private final String cpf;
    private final String numeroDaConta;
    private final float taxa;
    private float saldo;
    private final String banco;

    public Conta(String cpf, String numeroDaConta, float taxa, String banco) {
        this.numeroDaConta = numeroDaConta;
        this.banco = banco;
        this.taxa = taxa;
        this.saldo = 0;
        this.cpf = cpf;
    }

    public float getSaldo() {
        return this.saldo;
    }

    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }

    public float getTaxa() {
        return this.taxa;
    }

    public String getNumeroDaConta() {
        return this.numeroDaConta;
    }

    public void atualizarSaldo() {
        this.saldo = this.saldo - taxa;
    }

    public void depositar(float valor) {
        if (valor > 0) {
            this.saldo = this.saldo + valor;
        }
    }

    public boolean sacar(float valor) {
        boolean sacar = false;
        if (valor <= this.saldo && valor > 0) {
            this.saldo = this.saldo - valor;
            sacar = true;
        }
        return sacar;
    }


    public boolean procurarConta(String numeroDaConta, ArrayList<Conta> lista) {
        boolean encontrado = false;
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getNumeroDaConta().equals(numeroDaConta)) {
                encontrado = true;
                break;
            }
        }
        return encontrado;
    }

}
