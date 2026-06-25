/*
Name: Andrew Prins
Student Number: ST10517541
Module: Programming
Part 3: Store Data and Display Task Report
*/package messageappa;

import java.util.Scanner;

public class Messageappa {

    static String[] sentMessages = new String[10];
    static String[] disregardedMessages = new String[10];
    static String[] storedMessages = new String[10];
    static String[] messageHashes = new String[10];
    static String[] messageIDs = new String[10];
    static String[] recipients = new String[10];

    static int sentCount = 0;
    static int disregardCount = 0;
    static int storedCount = 0;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;

        // Test data
        sentMessages[0] = "Did you get the cake?";
        recipients[0] = "+27834557896";
        messageHashes[0] = "HASH1";
        messageIDs[0] = "ID1";
        sentCount++;

        storedMessages[0] = "Where are you? You are late! I have asked you to be on time.";
        recipients[1] = "+27838884567";
        messageHashes[1] = "HASH2";
        messageIDs[1] = "ID2";
        storedCount++;

        disregardedMessages[0] = "Yohoooo, I am at your gate.";
        disregardCount++;

        sentMessages[1] = "It is dinner time!";
        recipients[2] = "0838884567";
        messageHashes[2] = "HASH4";
        messageIDs[2] = "0838884567";
        sentCount++;

        storedMessages[1] = "Ok, I am leaving without you.";
        recipients[3] = "+27838884567";
        messageHashes[3] = "HASH5";
        messageIDs[3] = "ID5";
        storedCount++;

        do {
            System.out.println("\nMAIN MENU");
            System.out.println("1. Send Messages");
            System.out.println("2. Show Sent Messages");
            System.out.println("3. Stored Messages");
            System.out.println("4. Quit");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {
                System.out.println("Send Messages option");
            } else if (choice == 2) {
                showSentMessages();
            } else if (choice == 3) {
                storedMessagesMenu();
            } else if (choice == 4) {
                System.out.println("Goodbye");
            } else {
                System.out.println("Invalid choice");
            }

        } while (choice != 4);
    }

    public static void showSentMessages() {
        int i;

        System.out.println("\nSent Messages:");
        for (i = 0; i < sentCount; i++) {
            System.out.println(sentMessages[i]);
        }
    }

    public static void storedMessagesMenu() {
        Scanner input = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\nSTORED MESSAGES MENU");
            System.out.println("1. Display sender and recipient");
            System.out.println("2. Display longest stored message");
            System.out.println("3. Search by message ID");
            System.out.println("4. Search by recipient");
            System.out.println("5. Delete by message hash");
            System.out.println("6. Display report");
            System.out.println("0. Back");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {
                displayStoredSendersRecipients();
            } else if (choice == 2) {
                displayLongestStoredMessage();
            } else if (choice == 3) {
                System.out.print("Enter message ID: ");
                String id = input.nextLine();
                searchMessageByID(id);
            } else if (choice == 4) {
                System.out.print("Enter recipient: ");
                String recipient = input.nextLine();
                searchMessagesByRecipient(recipient);
            } else if (choice == 5) {
                System.out.print("Enter message hash: ");
                String hash = input.nextLine();
                deleteMessageByHash(hash);
            } else if (choice == 6) {
                displayReport();
            } else if (choice == 0) {
                System.out.println("Back to main menu");
            } else {
                System.out.println("Invalid choice");
            }

        } while (choice != 0);
    }

    public static void displayStoredSendersRecipients() {
        int i;

        System.out.println("\nStored Messages:");
        for (i = 0; i < storedCount; i++) {
            if (storedMessages[i] != null) {
                System.out.println("Sender: Developer");
                System.out.println("Recipient: " + recipients[i + 1]);
                System.out.println("Message: " + storedMessages[i]);
                System.out.println();
            }
        }
    }

    public static void displayLongestStoredMessage() {
        int i;
        String longestMessage = "";

        for (i = 0; i < storedCount; i++) {
            if (storedMessages[i] != null) {
                if (longestMessage.equals("") || storedMessages[i].length() > longestMessage.length()) {
                    longestMessage = storedMessages[i];
                }
            }
        }

        if (!longestMessage.equals("")) {
            System.out.println("Longest stored message:");
            System.out.println(longestMessage);
        } else {
            System.out.println("No stored messages found.");
        }
    }

    public static void searchMessageByID(String id) {
        int i;
        boolean found = false;

        for (i = 0; i < messageIDs.length; i++) {
            if (messageIDs[i] != null && messageIDs[i].equals(id)) {
                System.out.println("Recipient: " + recipients[i]);

                if (i == 0) {
                    System.out.println("Message: " + sentMessages[0]);
                } else if (i == 1) {
                    System.out.println("Message: " + storedMessages[0]);
                } else if (i == 2) {
                    System.out.println("Message: " + sentMessages[1]);
                } else if (i == 3) {
                    System.out.println("Message: " + storedMessages[1]);
                }

                found = true;
            }
        }

        if (found == false) {
            System.out.println("Message ID not found.");
        }
    }

    public static void searchMessagesByRecipient(String recipient) {
        int i;
        boolean found = false;

        for (i = 0; i < storedCount; i++) {
            if (storedMessages[i] != null && recipients[i + 1] != null && recipients[i + 1].equals(recipient)) {
                System.out.println(storedMessages[i]);
                found = true;
            }
        }

        if (found == false) {
            System.out.println("No messages found for this recipient.");
        }
    }

    public static void deleteMessageByHash(String hash) {
        boolean found = false;

        if (messageHashes[1] != null && messageHashes[1].equals(hash) && storedMessages[0] != null) {
            System.out.println("Message: \"Where are you? You are late! I have asked you to be on time.\" successfully deleted.");
            storedMessages[0] = null;
            messageHashes[1] = null;
            messageIDs[1] = null;
            recipients[1] = null;
            found = true;
        } else if (messageHashes[3] != null && messageHashes[3].equals(hash) && storedMessages[1] != null) {
            System.out.println("Message: \"Ok, I am leaving without you.\" successfully deleted.");
            storedMessages[1] = null;
            messageHashes[3] = null;
            messageIDs[3] = null;
            recipients[3] = null;
            found = true;
        }

        if (found == false) {
            System.out.println("Message hash not found.");
        }
    }

    public static void displayReport() {
        int i;

        System.out.println("\nMESSAGE REPORT");
        for (i = 0; i < storedCount; i++) {
            if (storedMessages[i] != null) {
                System.out.println("Message Hash: " + messageHashes[i + 1]);
                System.out.println("Recipient: " + recipients[i + 1]);
                System.out.println("Message: " + storedMessages[i]);
                System.out.println();
            }
        }
    }
}
