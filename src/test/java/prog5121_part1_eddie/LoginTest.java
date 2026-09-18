package prog5121_part1_eddie;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LoginTest {

    // Test username correctly formatted
    @Test
    public void testUsernameCorrectlyFormatted() {

        Login user = new Login(
                "kyl_1",
                "Password1!",
                "+27838968976",
                "Eddie",
                "Mabunda"
        );

        assertTrue(user.checkUserName());
    }

    // Test username incorrectly formatted
    @Test
    public void testUsernameIncorrectlyFormatted() {

        Login user = new Login(
                "eddie",
                "Password1!",
                "+27838968976",
                "Eddie",
                "Mabunda"
        );

        assertFalse(user.checkUserName());
    }

    // Test password meets complexity requirements
    @Test
    public void testPasswordMeetsComplexity() {

        Login user = new Login(
                "kyl_1",
                "Password1!",
                "+27838968976",
                "Eddie",
                "Mabunda"
        );

        assertTrue(user.checkPasswordComplexity());
    }

    // Test password does not meet complexity requirements
    @Test
    public void testPasswordDoesNotMeetComplexity() {

        Login user = new Login(
                "kyl_1",
                "password",
                "+27838968976",
                "Eddie",
                "Mabunda"
        );

        assertFalse(user.checkPasswordComplexity());
    }

    // Test cellphone number correctly formatted
    @Test
    public void testCellPhoneCorrectlyFormatted() {

        Login user = new Login(
                "kyl_1",
                "Password1!",
                "+27838968976",
                "Eddie",
                "Mabunda"
        );

        assertTrue(user.checkCellPhoneNumber());
    }

    // Test cellphone number incorrectly formatted
    @Test
    public void testCellPhoneIncorrectlyFormatted() {

        Login user = new Login(
                "kyl_1",
                "Password1!",
                "08966553",
                "Eddie",
                "Mabunda"
        );

        assertFalse(user.checkCellPhoneNumber());
    }

    // Test successful login
    @Test
    public void testLoginSuccessful() {

        Login user = new Login(
                "kyl_1",
                "Password1!",
                "+27838968976",
                "Eddie",
                "Mabunda"
        );

        assertTrue(
                user.loginUser("kyl_1", "Password1!")
        );
    }

    // Test failed login
    @Test
    public void testLoginFailed() {

        Login user = new Login(
                "kyl_1",
                "Password1!",
                "+27838968976",
                "Eddie",
                "Mabunda"
        );

        assertFalse(
                user.loginUser("wrong", "wrong")
        );
    }

    // Test successful registration message
    @Test
    public void testSuccessfulRegistrationMessage() {

        Login user = new Login(
                "kyl_1",
                "Password1!",
                "+27838968976",
                "Eddie",
                "Mabunda"
        );

        assertEquals(
                "User registered successfully.",
                user.registerUser()
        );
    }

    // Test successful login message
    @Test
    public void testSuccessfulLoginMessage() {

        Login user = new Login(
                "kyl_1",
                "Password1!",
                "+27838968976",
                "Eddie",
                "Mabunda"
        );

        assertEquals(
                "Welcome Eddie, Mabunda it is great to see you again.",
                user.returnLoginStatus(true)
        );
    }

    // Test failed login message
    @Test
    public void testFailedLoginMessage() {

        Login user = new Login(
                "kyl_1",
                "Password1!",
                "+27838968976",
                "Eddie",
                "Mabunda"
        );

        assertEquals(
                "Username or password incorrect, please try again.",
                user.returnLoginStatus(false)
        );
    }
}