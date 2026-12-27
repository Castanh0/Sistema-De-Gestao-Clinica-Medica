package excecoes;

public class ConsultaInvalidaException extends RuntimeException {
    public ConsultaInvalidaException(String message) {
        super(message);
    }
}
