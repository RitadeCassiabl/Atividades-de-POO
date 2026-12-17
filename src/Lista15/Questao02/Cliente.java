package Lista15.Questao02;
import java.util.*;
import java.util.regex.Pattern;
import Lista15.Questao02.Exceptions.*;

public class Cliente {
    private String cpf;
    private String nome;
    private ArrayList<Pagamento> pagamentos;

    public Cliente(String cpf, String nome, ArrayList<Pagamento> pagamentos) {
        this.cpf = cpf;
        this.nome = nome;
        this.pagamentos = pagamentos;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public ArrayList<Pagamento> getPagamentos() {
        return pagamentos;
    }

    public void addPagamento(Pagamento pagamento) {
        for (Pagamento p : this.pagamentos) {
            if (pagamento.getCodigoTransacao().equals(p.getCodigoTransacao())) {
                throw new PagamentoJaExisteException("O pagamento já foi registrado!");
            }
        }

        this.pagamentos.add(pagamento);
    }

    public static boolean validarCpf(String cpf) {
        Pattern cpfRegex = Pattern.compile("\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}");
        return cpfRegex.matcher(cpf).matches();
    }

    public void listarPagamentos() {
        for (Pagamento p : this.pagamentos) {
            IO.print("\n===========");
            IO.print("\nCódigo da transação: " + p.getCodigoTransacao());
            IO.print("\nData do pagamento: " + p.getDataPagamento());
            IO.print("\nValor da final da compra: " + p.calcularValorFinal() + "\n");
        }
    }
}
