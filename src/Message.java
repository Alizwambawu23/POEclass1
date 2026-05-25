import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.File;
import java.util.Scanner;
import org.json.JSONObject;
import org.json.JSONArray;

public class Message {

    private static int messageCount = 0;

    private static String generateMessageId() {
        return "MSG" + System.currentTimeMillis();
    }

    private static String generateMessageHash(String messageId, int count, String message) {
        String[] words = message.trim().split("\\s+");
        String first = words.length > 0 ? words[0] : "";
        String last = words.length > 1 ? words[words.length - 1] : first;

        return messageId.substring(0, 2) + ":" + count + ":" + first.toUpperCase() + last.toUpperCase();
    }

    public static void main(String[] args) {
        startChat();
    }

    public static void startChat() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println(" Welcome to QuickChat ");
            System.out.println("Select transaction:");
            System.out.println("Option 1 - Select QuickChat");
            System.out.println("Option 2 - Send QuickChat");
            System.out.println("Option 3 - Quit QuickChat");
            System.out.print("Enter your Option (1, 2 or 3): ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("You selected: Select QuickChat");
                    System.out.println("This feature is coming soon, please stay tuned.");
                    break;

                case 2:
                    System.out.println("You selected: Send QuickChat");
                    String recipient = "";

                    do {
                        System.out.print("Enter your number (must start with +27 and be exactly 12 characters): ");
                        recipient = scanner.nextLine();
                    } while (!(recipient.startsWith("+27") && recipient.length() == 12));

                    System.out.print("Enter your QuickChat (must be 250 characters or less): ");
                    String messageText = scanner.nextLine();

                    if (messageText.length() > 250) {
                        System.out.println("Please enter a QuickChat of less than 250 characters.");
                        break;
                    }

                    String messageId = generateMessageId();
                    int currentMessageCount = ++messageCount;
                    String messageHash = generateMessageHash(messageId, currentMessageCount, messageText);

                    System.out.println("MessageHash: " + messageHash);

                    System.out.println("Choose an Option:");
                    System.out.println("Option 1 - Send QuickChat");
                    System.out.println("Option 2 - Disregard QuickChat");
                    System.out.println("Option 3 - Store QuickChat to send later");
                    System.out.print("Enter option: ");

                    int subChoice = scanner.nextInt();
                    scanner.nextLine();

                    switch (subChoice) {
                        case 1:
                            System.out.print("Sending QuickChat to " + recipient + ".....");
                            System.out.println("Message sent successfully!");
                            break;
                        case 2:
                            System.out.println("QuickChat disregarded.");
                            break;
                        case 3:
                            System.out.println("QuickChat stored to send later.");
                            storeMessageToTextFile(messageId, recipient, messageText, messageHash);
                            storeMessageToJsonFile(messageId, recipient, messageText, messageHash);
                            break;
                        default:
                            System.out.println("Invalid option. QuickChat not processed.");
                            break;
                    }
                    break;

                case 3:
                    System.out.println("Quitting QuickChat-Goodbye!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice. Please enter 1, 2 or 3.");
            }
            System.out.println();
        }
    }

    private static void storeMessageToTextFile(String id, String recipient, String message, String hash) {
        try (FileWriter file = new FileWriter("Stored_message.txt", true)) {
            file.write("Message ID: " + id + "\n");
            file.write("Recipient: " + recipient + "\n");
            file.write("Message: " + message + "\n");
            file.write("Hash: " + hash + "\n\n");

            System.out.println("Message stored successfully in text file.");
        } catch (IOException e) {
            System.out.println("Error saving to file.");
            e.printStackTrace();
        }
    }

    private static void storeMessageToJsonFile(String messageID, String recipient, String messageText, String messageHash) {
        try {
            JSONObject msgObj = new JSONObject();
            msgObj.put("MessageID", messageID);
            msgObj.put("MessageHash", messageHash);
            msgObj.put("Recipient", recipient);
            msgObj.put("Message", messageText);

            JSONArray jsonArray = new JSONArray();
            File file = new File("storedMessages.json");

            if (file.exists()) {
                String content = new String(Files.readAllBytes(Paths.get("storedMessages.json")));
                jsonArray = new JSONArray(content);
            }

            jsonArray.put(msgObj);
            Files.write(Paths.get("storedMessages.json"), jsonArray.toString(2).getBytes());

            System.out.println("Message stored successfully in JSON file.");
        } catch (Exception e) {
            System.out.println("Error storing message: " + e.getMessage());
        }
    }
}
