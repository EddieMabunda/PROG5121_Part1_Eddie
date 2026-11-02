
package prog5121_part1_eddie;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class MessageTest {

    @BeforeEach
    public void resetMessages() {
        Message.resetMessagesForTesting();
    }

    // PART 2 TESTS

    @Test
    public void testValidMessageID() {
        Message message = new Message("0012345678",
                "+27718693002", "Hello there", 0);
        assertTrue(message.checkMessageID());
    }

    @Test
    public void testMessageIDTooLong() {
        Message message = new Message("00123456789",
                "+27718693002", "Hello there", 0);
        assertFalse(message.checkMessageID());
    }

    @Test
    public void testValidRecipient() {
        Message message = new Message("0012345678",
                "+27718693002", "Hello there", 0);
        assertEquals("Cell phone number successfully captured.",
                message.checkRecipientCell());
    }

    @Test
    public void testInvalidRecipient() {
        Message message = new Message("0012345678",
                "08575975889", "Hello there", 0);
        assertEquals(
                "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.",
                message.checkRecipientCell());
    }

    @Test
    public void testMessageLengthValid() {
        Message message = new Message("0012345678",
                "+27718693002", "Hello there", 0);
        assertEquals("Message ready to send.",
                message.checkMessageLength());
    }

    @Test
    public void testMessageLengthInvalid() {
        String longText = "A".repeat(251);
        Message message = new Message("0012345678",
                "+27718693002", longText, 0);
        assertEquals(
                "Message exceeds 250 characters by 1; please reduce the size.",
                message.checkMessageLength());
    }

    @Test
    public void testMessageHash() {
        Message message = new Message("0012345678",
                "+27718693002",
                "Hi Mike, can you join us for dinner tonight?", 0);
        assertEquals("00:0:HITONIGHT",
                message.createMessageHash());
    }

    @Test
    public void testGeneratedMessageIDHasTenDigits() {
        String id = Message.generateMessageID();
        assertTrue(id.matches("\\d{10}"));
    }

    @Test
    public void testSendMessage() {
        Message message = new Message("0012345678",
                "+27718693002", "Hello there", 0);
        assertEquals("Message successfully sent.",
                message.SentMessage(1));
    }

    @Test
    public void testDiscardMessage() {
        Message message = new Message("0012345678",
                "+27718693002", "Hello there", 0);
        assertEquals("Press 0 to delete the message.",
                message.SentMessage(2));
    }

    @Test
    public void testStoreMessage() {
        Message message = new Message("0012345678",
                "+27718693002", "Hello there", 0);
        assertEquals("Message successfully stored.",
                message.SentMessage(3));
    }

    @Test
    public void testMessageDetails() {
        Message message = new Message("0012345678",
                "+27718693002", "Hello Mike", 0);
        String details = message.printMessageDetails();

        assertTrue(details.contains("Message ID:"));
        assertTrue(details.contains("Message Hash:"));
        assertTrue(details.contains("Recipient:"));
        assertTrue(details.contains("Message: Hello Mike"));
    }

    // PART 3 TESTS

    @Test
    public void testDisplaySentMessages() {
        Message message = new Message("0012345678",
                "+27718693002", "Hello Mike", 0, "Eddie");

        message.SentMessage(1);

        String result = message.displaySentMessages();

        assertTrue(result.contains("Eddie"));
        assertTrue(result.contains("+27718693002"));
    }

    @Test
    public void testDisplayLongestMessage() {
        Message shortMessage = new Message("0012345678",
                "+27718693002", "Hello", 0);

        Message longMessage = new Message("0012345679",
                "+27718693002", "This is my longest message", 1);

        shortMessage.SentMessage(1);
        longMessage.SentMessage(1);

        assertTrue(longMessage.displayLongestMessage()
                .contains("This is my longest message"));
    }

    @Test
    public void testSearchMessageID() {
        Message message = new Message("0012345678",
                "+27718693002", "Hello Mike", 0);

        message.SentMessage(1);

        String result = message.searchMessageID("0012345678");

        assertTrue(result.contains("+27718693002"));
        assertTrue(result.contains("Hello Mike"));
    }

    @Test
    public void testSearchRecipient() {
        Message message = new Message("0012345678",
                "+27718693002", "Hello Mike", 0);

        message.SentMessage(1);

        assertTrue(message.searchRecipient("+27718693002")
                .contains("Hello Mike"));
    }

    @Test
    public void testDeleteMessage() {
        Message message = new Message("0012345678",
                "+27718693002", "Stored message", 0);

        message.SentMessage(3);

        String result = message.deleteMessage(
                message.getMessageHash());

        assertEquals("Message successfully deleted.", result);
        assertEquals(0, message.getStoredCount());
    }

    @Test
    public void testDisplayReport() {
        Message message = new Message("0012345678",
                "+27718693002", "Report test message", 0);

        message.SentMessage(1);

        String result = message.displayReport();

        assertTrue(result.contains("SENT MESSAGES REPORT"));
        assertTrue(result.contains("Report test message"));
        assertTrue(result.contains("Total sent messages: 1"));
    }
}

