package prog5121_part1_eddie;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LoginTest {

    //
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

    @Test
    public void testLoginSuccessful() {
        Login user = new Login(
                "kyl_1",
                "Password1!",
                "+27838968976",
                "Eddie",
                "Mabunda"
        );

        assertTrue(user.loginUser("kyl_1", "Password1!"));
    }

    @Test
    public void testLoginFailed() {
        Login user = new Login(
                "kyl_1",
                "Password1!",
                "+27838968976",
                "Eddie",
                "Mabunda"
        );

        assertFalse(user.loginUser("wrong", "wrong"));
    }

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