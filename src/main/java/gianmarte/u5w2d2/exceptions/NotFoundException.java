package gianmarte.u5w2d2.exceptions;

public class NotFoundException extends RuntimeException {
    public NotFoundException(long message) {
        super("Non ho trovato l'utente con l'id: " + message);
    }
}
