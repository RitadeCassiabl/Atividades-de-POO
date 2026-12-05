package Lista15.Questao01.Exceptions;

public class ValorInvalidoException extends IllegalArgumentException {
    public ValorInvalidoException() {
    }
    public ValorInvalidoException(String message) {
        super(message);
    }
}
