package upb.edu.co.fairticket.domain.exception;

public final class EmailAlreadyRegisteredException extends DomainException {
    public EmailAlreadyRegisteredException(String message) {
        super(message);
    }
}
