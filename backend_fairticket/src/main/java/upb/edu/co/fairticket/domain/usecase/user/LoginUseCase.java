package upb.edu.co.fairticket.domain.usecase.user;

import lombok.RequiredArgsConstructor;
import upb.edu.co.fairticket.domain.exception.InvalidCredentialsException;
import upb.edu.co.fairticket.domain.exception.UserNotFoundException;
import upb.edu.co.fairticket.domain.model.User;
import upb.edu.co.fairticket.domain.model.valueobjects.Email;
import upb.edu.co.fairticket.domain.port.HashProcessor;
import upb.edu.co.fairticket.domain.port.UserRepository;

@RequiredArgsConstructor
public class LoginUseCase {

    private final UserRepository userRepository;
    private final HashProcessor hashProcessor;

    public User execute(String emailStr, String password) {
        Email email = new Email(emailStr);

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User not found with email: " + emailStr));

        if (!hashProcessor.matches(password, user.getPasswordHash())) {
            throw new InvalidCredentialsException("Invalid credentials");
        }

        return user;
    }
}
