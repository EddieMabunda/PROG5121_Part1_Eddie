
package prog5121_part1_eddie;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.SecureRandom;
import java.util.Locale;

public class Message {

    private static final SecureRandom RANDOM = new SecureRandom();
    private static final int MAX_MESSAGES = 100;

    // Part 3 arrays
    private static final Message[] sentMessages = new Message[MAX_MESSAGES];
    private static final Message[] disregardedMessages = new Message[MAX_MESSAGES];
    private static final Message[] storedMessages = new Message[MAX_MESSAGES];
    private static final String[] messageHashes = new String[MAX_MESSAGES];
    private static final String[] messageIDs = new String[MAX_MESSAGES];

    private static int sentCount = 0;
    private static int disregardedCount = 0;
    private static int storedCount = 0;
    private static int allMessageCount = 0;
    private static int totalMessagesSent = 0;

    private final String messageID;
    private final String recipientCell;
    private final String messageText;
    private final int messageNumber;
    private final String messageHash;
    private final String sender;

    public Message(String messageID, String recipientCell,
                   String messageText, int messageNumber) {
        this(messageID, recipientCell, messageText, messageNumber,
                "QuickChat User");
    }

    public Message(String messageID, String recipientCell,
                   String messageText, int messageNumber,
                   String sender) {
        this.messageID = messageID;
        this.recipientCell = recipientCell;
        this.messageText = messageText;
        this.messageNumber = messageNumber;
        this.sender = sender;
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

    public String getSender() {
        return sender;
    }

    public boolean checkMessageID() {
        return messageID != null && messageID.matches("\\d{1,10}");
    }

    public String checkRecipientCell() {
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

    private void recordMessageIDAndHash() {
        if (allMessageCount < MAX_MESSAGES) {
            messageIDs[allMessageCount] = messageID;
            messageHashes[allMessageCount] = messageHash;
            allMessageCount++;
        }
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

                if (sentCount >= MAX_MESSAGES) {
                    return "The sent messages array is full.";
                }

                sentMessages[sentCount++] = this;
                totalMessagesSent++;
                recordMessageIDAndHash();
                return "Message successfully sent.";

            case 2:
                if (disregardedCount >= MAX_MESSAGES) {
                    return "The disregarded messages array is full.";
                }

                disregardedMessages[disregardedCount++] = this;
                recordMessageIDAndHash();
                return "Press 0 to delete the message.";

            case 3:
                if (storedCount >= MAX_MESSAGES) {
                    return "The stored messages array is full.";
                }

                storedMessages[storedCount++] = this;
                recordMessageIDAndHash();
                storeMessage();
                return "Message successfully stored.";

            default:
                return "Invalid choice. Please select 1, 2, or 3.";
        }
    }

    public String SentMessage() {
        java.util.Scanner scanner = new java.util.Scanner(System.in);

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

    public String printWMessages() {
        StringBuilder output = new StringBuilder();

        for (int i = 0; i < sentCount; i++) {
            output.append(sentMessages[i].printMessageDetails())
                    .append("\n\n");
        }

        return output.toString();
    }

    public String printMessageDetails() {
        return "Message ID: " + messageID
                + "\nMessage Hash: " + messageHash
                + "\nSender: " + sender
                + "\nRecipient: " + recipientCell
                + "\nMessage: " + messageText;
    }

    public int returnTotalMessagess() {
        return totalMessagesSent;
    }

    // Part 3: Display sender and recipient of all sent messages
    public String displaySentMessages() {
        StringBuilder output = new StringBuilder();

        if (sentCount == 0) {
            return "There are no sent messages.";
        }

        for (int i = 0; i < sentCount; i++) {
            Message message = sentMessages[i];
            output.append("Sender: ").append(message.sender)
                    .append("\nRecipient: ").append(message.recipientCell)
                    .append("\n\n");
        }

        return output.toString();
    }

    // Part 3: Find the longest sent message
    public String displayLongestMessage() {
        if (sentCount == 0) {
            return "There are no sent messages.";
        }

        Message longest = sentMessages[0];

        for (int i = 1; i < sentCount; i++) {
            if (sentMessages[i].messageText.length()
                    > longest.messageText.length()) {
                longest = sentMessages[i];
            }
        }

        return "Longest sent message:\n" + longest.messageText;
    }

    // Part 3: Search using a message ID
    public String searchMessageID(String id) {
        for (int i = 0; i < sentCount; i++) {
            if (sentMessages[i].messageID.equals(id)) {
                return "Recipient: " + sentMessages[i].recipientCell
                        + "\nMessage: " + sentMessages[i].messageText;
            }
        }

        for (int i = 0; i < storedCount; i++) {
            if (storedMessages[i].messageID.equals(id)) {
                return "Recipient: " + storedMessages[i].recipientCell
                        + "\nMessage: " + storedMessages[i].messageText;
            }
        }

        return "Message ID not found.";
    }

    // Part 3: Search for messages sent to a recipient
    public String searchRecipient(String recipient) {
        StringBuilder output = new StringBuilder();

        for (int i = 0; i < sentCount; i++) {
            if (sentMessages[i].recipientCell.equals(recipient)) {
                output.append(sentMessages[i].printMessageDetails())
                        .append("\n\n");
            }
        }

        if (output.length() == 0) {
            return "No sent messages found for this recipient.";
        }

        return output.toString();
    }

    // Part 3: Delete a stored message using its hash
    public String deleteMessage(String hash) {
        for (int i = 0; i < storedCount; i++) {
            if (storedMessages[i].messageHash.equals(hash)) {
                for (int j = i; j < storedCount - 1; j++) {
                    storedMessages[j] = storedMessages[j + 1];
                }

                storedMessages[storedCount - 1] = null;
                storedCount--;
                return "Message successfully deleted.";
            }
        }

        return "Message hash not found in stored messages.";
    }

    // Part 3: Display a full report of sent messages
    public String displayReport() {
        StringBuilder output = new StringBuilder();

        output.append("===== SENT MESSAGES REPORT =====\n");
        output.append("Total sent messages: ").append(sentCount).append("\n\n");

        if (sentCount == 0) {
            output.append("There are no sent messages.");
        } else {
            for (int i = 0; i < sentCount; i++) {
                output.append("Message ").append(i + 1).append("\n");
                output.append(sentMessages[i].printMessageDetails());
                output.append("\n\n");
            }
        }

        return output.toString();
    }

    public int getSentCount() {
        return sentCount;
    }

    public int getDisregardedCount() {
        return disregardedCount;
    }

    public int getStoredCount() {
        return storedCount;
    }

    public static String[] getMessageIDs() {
        return messageIDs.clone();
    }

    public static String[] getMessageHashes() {
        return messageHashes.clone();
    }

    public void storeMessage() {
        Path file = Path.of("messages.json");

        String object = "{"
                + "\"messageID\":\"" + escapeJson(messageID) + "\","
                + "\"messageHash\":\"" + escapeJson(messageHash) + "\","
                + "\"sender\":\"" + escapeJson(sender) + "\","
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
                throw new IOException("messages.json is not a JSON array.");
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
    
    public static void resetMessagesForTesting() {
    java.util.Arrays.fill(sentMessages, null);
    java.util.Arrays.fill(disregardedMessages, null);
    java.util.Arrays.fill(storedMessages, null);
    java.util.Arrays.fill(messageHashes, null);
    java.util.Arrays.fill(messageIDs, null);

    sentCount = 0;
    disregardedCount = 0;
    storedCount = 0;
    allMessageCount = 0;
    totalMessagesSent = 0;
}
}

