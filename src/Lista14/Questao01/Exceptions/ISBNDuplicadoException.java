package Lista14.Questao01.Exceptions;

public class ISBNDuplicadoException extends IllegalStateException {

    public ISBNDuplicadoException() {}

    public ISBNDuplicadoException(String message) {
        super(message);
    }
}
