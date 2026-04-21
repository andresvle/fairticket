package upb.edu.co.fairticket.domain.port;

public interface HashProcessor {
    String hash(String rawPassword);
    boolean matches(String rawPassword, String hashedPassword);
}
