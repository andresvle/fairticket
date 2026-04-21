package upb.edu.co.fairticket.domain.exception;

public sealed class DomainException extends RuntimeException
    permits TicketNotAvailableException, MaxTicketsExceededException,
            EventNotActiveException, EventSaleClosedException,
            UserNotFoundException, InvalidPurchaseException,
            InvalidCredentialsException, EmailAlreadyRegisteredException {
    
    public DomainException(String message) {
        super(message);
    }
}
