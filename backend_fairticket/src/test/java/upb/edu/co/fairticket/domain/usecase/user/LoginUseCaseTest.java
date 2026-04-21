package upb.edu.co.fairticket.domain.usecase.user;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import upb.edu.co.fairticket.domain.exception.InvalidCredentialsException;
import upb.edu.co.fairticket.domain.exception.UserNotFoundException;
import upb.edu.co.fairticket.domain.model.User;
import upb.edu.co.fairticket.domain.model.valueobjects.Email;
import upb.edu.co.fairticket.domain.port.HashProcessor;
import upb.edu.co.fairticket.domain.port.UserRepository;

import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LoginUseCaseTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private HashProcessor hashProcessor;

    @InjectMocks
    private LoginUseCase loginUseCase;

    @Test
    void testLoginSuccess() {
        User carlos = User.createBuyer("Carlos Vives", new Email("carlos@santamarta.com"), "hashedPass");
        when(userRepository.findByEmail(any(Email.class))).thenReturn(Optional.of(carlos));
        when(hashProcessor.matches("password123", "hashedPass")).thenReturn(true);

        User result = loginUseCase.execute("carlos@santamarta.com", "password123");

        assertNotNull(result);
        assertEquals("Carlos Vives", result.getName());
        assertEquals("carlos@santamarta.com", result.getEmail().value());
        verify(hashProcessor).matches("password123", "hashedPass");
    }

    @Test
    void testLoginUserNotFound() {
        when(userRepository.findByEmail(any(Email.class))).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class,
            () -> loginUseCase.execute("noexiste@test.com", "password123"));
    }

    @Test
    void testLoginInvalidPassword() {
        User shakira = User.createBuyer("Shakira", new Email("shakira@barranquilla.com"), "hashedPass");
        when(userRepository.findByEmail(any(Email.class))).thenReturn(Optional.of(shakira));
        when(hashProcessor.matches("wrongPassword", "hashedPass")).thenReturn(false);

        assertThrows(InvalidCredentialsException.class,
            () -> loginUseCase.execute("shakira@barranquilla.com", "wrongPassword"));
    }
}
