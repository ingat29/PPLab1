package exceptions;

public class ProdusRepoOverflowException extends RuntimeException {
    public ProdusRepoOverflowException(String message) {
        super(message);
    }
}
