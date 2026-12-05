package Lista15.Questao01;

import Lista15.Questao01.Exceptions.ValorInvalidoException;

public class AssistenteAdministrativo extends Funcionario {
    public AssistenteAdministrativo(String matricula, String nome, double salarioBase) {
        super(matricula, nome, salarioBase);
    }

    @Override
    public void aplicarAumento() {
        if (super.getSalarioBase() < 0) {
            throw new ValorInvalidoException("Valor inválido!");
        } else {
            double result = super.getSalarioBase() * 1.05;
            super.setSalarioBase(result);
        }

    }
}
