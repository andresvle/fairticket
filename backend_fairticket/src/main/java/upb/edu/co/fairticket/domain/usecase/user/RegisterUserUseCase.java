package upb.edu.co.fairticket.domain.usecase.user;

import lombok.RequiredArgsConstructor;
import upb.edu.co.fairticket.domain.model.User;
import upb.edu.co.fairticket.domain.model.valueobjects.Email;
import upb.edu.co.fairticket.domain.port.HashProcessor;
import upb.edu.co.fairticket.domain.port.UserRepository;
import upb.edu.co.fairticket.domain.exception.EmailAlreadyRegisteredException;

@RequiredArgsConstructor
public class RegisterUserUseCase {
    private final UserRepository userRepository;
    private final HashProcessor hashProcessor;

    public User registerBuyer(String name, String emailStr, String password) {
        Email email = new Email(emailStr);
        if (userRepository.findByEmail(email).isPresent()) {
            throw new EmailAlreadyRegisteredException("Email already registered: " + emailStr);
        }
        String passwordHash = hashProcessor.hash(password);
        User user = User.createBuyer(name, email, passwordHash);
        return userRepository.save(user);
    }
    
    public User registerOrganizer(String name, String emailStr, String password) {
        Email email = new Email(emailStr);
        if (userRepository.findByEmail(email).isPresent()) {
            throw new EmailAlreadyRegisteredException("Email already registered: " + emailStr);
        }
        String passwordHash = hashProcessor.hash(password);
        User user = User.createOrganizer(name, email, passwordHash);
        return userRepository.save(user);
    }
}
