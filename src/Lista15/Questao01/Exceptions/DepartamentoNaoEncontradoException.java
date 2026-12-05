package Lista15.Questao01.Exceptions;

public class DepartamentoNaoEncontradoException extends RuntimeException {
    public DepartamentoNaoEncontradoException() {}

    public DepartamentoNaoEncontradoException(String message) {
        super(message);
    }
}
