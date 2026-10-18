
package prog5121_part1_eddie;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Message {

    private static final SecureRandom RANDOM = new SecureRandom();
    private static final List<Message> SENT_MESSAGES = new ArrayList<>();
    private static int totalMessagesSent = 0;

    private final String messageID;
    private final String recipientCell;
    private final String messageText;
    private final int messageNumber;
    private final String messageHash;

    public Message(String messageID, String recipientCell,
                   String messageText, int messageNumber) {
        this.messageID = messageID;
        this.recipientCell = recipientCell;
        this.messageText = messageText;
        this.messageNumber = messageNumber;
        this.messageHash = createMessageHash();
    }

    public static String generateMessageID() {
        long value = RANDOM.nextLong(10_000_000_000L);
        return String.format(Locale.ROOT, "%010d", value);
    }

    public String getMessageID() {
        return messageID;
    }

    public String getMessageHash() {
        return messageHash;
    }

    public String getRecipientCell() {
        return recipientCell;
    }

    public String getMessageText() {
        return messageText;
    }

    public boolean checkMessageID() {
        return messageID != null
                && messageID.matches("\\d{1,10}");
    }

    public String checkRecipientCell() {
        // The brief's first supplied test number is +27718693002.
        if (recipientCell != null
                && recipientCell.matches("^\\+27\\d{9}$")) {
            return "Cell phone number successfully captured.";
        }

        return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
    }

    public String checkMessageLength() {
        if (messageText == null) {
            return "Please enter a message of less than 250 characters.";
        }

        if (messageText.length() > 250) {
            int excess = messageText.length() - 250;
            return "Message exceeds 250 characters by " + excess
                    + "; please reduce the size.";
        }

        return "Message ready to send.";
    }

    public String createMessageHash() {
        if (messageID == null || messageID.length() < 2
                || messageText == null
                || messageText.trim().isEmpty()) {
            return "";
        }

        String[] words = messageText.trim().split("\\s+");

        String firstWord = words[0].replaceAll("[^\\p{L}\\p{N}]", "");
        String lastWord = words[words.length - 1]
                .replaceAll("[^\\p{L}\\p{N}]", "");

        return (messageID.substring(0, 2) + ":"
                + messageNumber + ":"
                + firstWord + lastWord).toUpperCase(Locale.ROOT);
    }

    public String SentMessage(int choice) {
        switch (choice) {
            case 1:
                if (!checkMessageLength().equals("Message ready to send.")) {
                    return checkMessageLength();
                }

                if (!checkRecipientCell().equals(
                        "Cell phone number successfully captured.")) {
                    return checkRecipientCell();
                }

                SENT_MESSAGES.add(this);
                totalMessagesSent++;
                return "Message successfully sent.";

            case 2:
                return "Press 0 to delete the message.";

            case 3:
                storeMessage();
                return "Message successfully stored.";

            default:
                return "Invalid choice. Please select 1, 2, or 3.";
        }
    }

    public String SentMessage() {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("1. Send Message");
            System.out.println("2. Disregard Message");
            System.out.println("3. Store Message to send later");
            System.out.print("Choose an option: ");

            if (!scanner.hasNextInt()) {
                scanner.nextLine();
                return "Invalid choice. Please select 1, 2, or 3.";
            }

            return SentMessage(scanner.nextInt());
        }
    }

    public String printWMessages() {
        StringBuilder output = new StringBuilder();

        for (Message message : SENT_MESSAGES) {
            output.append(message.printMessageDetails()).append("\n");
        }

        return output.toString();
    }

    public String printMessageDetails() {
        return "Message ID: " + messageID
                + "\nMessage Hash: " + messageHash
                + "\nRecipient: " + recipientCell
                + "\nMessage: " + messageText;
    }

    public int returnTotalMessagess() {
        return totalMessagesSent;
    }

    public void storeMessage() {
        Path file = Path.of("messages.json");

        String object = "{"
                + "\"messageID\":\"" + escapeJson(messageID) + "\","
                + "\"messageHash\":\"" + escapeJson(messageHash) + "\","
                + "\"recipient\":\"" + escapeJson(recipientCell) + "\","
                + "\"message\":\"" + escapeJson(messageText) + "\""
                + "}";

        try {
            String existing = Files.exists(file)
                    ? Files.readString(file, StandardCharsets.UTF_8).trim()
                    : "";

            String updated;

            if (existing.isEmpty() || existing.equals("[]")) {
                updated = "[" + object + "]";
            } else if (existing.endsWith("]")) {
                updated = existing.substring(0, existing.length() - 1)
                        + "," + object + "]";
            } else {
                throw new IOException(
                        "messages.json is not a JSON array.");
            }

            Files.writeString(file, updated, StandardCharsets.UTF_8);
        } catch (IOException e) {
            System.err.println("Could not store message: " + e.getMessage());
        }
    }

    private String escapeJson(String value) {
        if (value == null) {
            return "";
        }

        return value.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }
}