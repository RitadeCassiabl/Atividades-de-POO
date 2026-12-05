package Lista14.Questao01.Exceptions;

public class LivroNaoEncontradoException extends IllegalArgumentException {

    public LivroNaoEncontradoException() {}

    public LivroNaoEncontradoException(String message) {
        super(message);
    }
}
