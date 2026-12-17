package Lista12.Questao04.Classes;

public abstract class Conta {
    private final String numero;
    private final String agencia;
    private final String nomeCliente;
    private double saldo;

    public Conta(String numero, String agencia, String nomeCliente, double saldo) {
        this.numero = numero;
        this.agencia = agencia;
        this.nomeCliente = nomeCliente;
        this.saldo = saldo;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String getAgencia() {
        return agencia;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public String getNumero() {
        return numero;
    }


    public void creditar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
        }
    }

    abstract void debitar(double valor);

    abstract void atualizar();
}
