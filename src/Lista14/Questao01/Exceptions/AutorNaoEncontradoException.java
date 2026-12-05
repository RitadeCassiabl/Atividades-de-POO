package Lista14.Questao01.Exceptions;

public class AutorNaoEncontradoException extends IllegalArgumentException {

    public AutorNaoEncontradoException() {}

    public AutorNaoEncontradoException(String message) {
        super(message);
    }
}
