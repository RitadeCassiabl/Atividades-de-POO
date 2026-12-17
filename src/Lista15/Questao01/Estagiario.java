package Lista15.Questao01;

import Lista15.Questao01.Exceptions.ValorInvalidoException;

public class Estagiario extends Funcionario {
    public Estagiario(String matricula, String nome, double salarioBase) {
        super(matricula, nome, salarioBase);
    }

    @Override
    public void aplicarAumento() {
        if (getSalarioBase() <= 0) {
            throw new ValorInvalidoException("Os valores dos salários dos funcionários do departamento devem ser maiores que 0!");
        } else {
            double result = getSalarioBase() * 1.05;
            super.setSalarioBase(result);
        }
    }

    @Override
    public double getSalarioBase() {
        return super.getSalarioBase() * 0.60;
    }
}
