package Lista14.Questao01.Exceptions;

public class EditoraNaoEncontradaException extends IllegalArgumentException {

    public EditoraNaoEncontradaException() {}

    public EditoraNaoEncontradaException(String message) {
        super(message);
    }
}
