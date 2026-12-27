package excecoes;

public class PagamentoDuplicadoException extends RuntimeException {
    public PagamentoDuplicadoException(String message) {
        super(message);
    }
}
