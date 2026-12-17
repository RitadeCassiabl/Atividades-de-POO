package Lista15.Questao01.Exceptions;

public class FuncionarioJaExisteException extends IllegalArgumentException {

    public FuncionarioJaExisteException(String message) {
        super(message);
    }
}
