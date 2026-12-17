package Lista15.Questao02.Exceptions;

public class PagamentoJaExisteException extends RuntimeException {
    public PagamentoJaExisteException(String message) {
        super(message);
    }
}
