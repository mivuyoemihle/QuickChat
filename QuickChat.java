/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quickchat;

/**
 *
 * @author Student
 */
import java.util.*;
import java.io.*;

public class QuickChat {

    Scanner input = new Scanner(System.in);

    ArrayList<MessageData> sentMessages = new ArrayList<>();
    ArrayList<MessageData> storedMessages = new ArrayList<>();
    ArrayList<MessageData> disregardedMessages = new ArrayList<>();

    ArrayList<String> messageIDs = new ArrayList<>();
    ArrayList<String> messageHashes = new ArrayList<>();

    public static void main(String[] args) {
        QuickChat app = new QuickChat();
        app.run();
    }

    public void run() {

        int choice;

        do {
            System.out.println("\n===== QUICKCHAT SYSTEM =====");
            System.out.println("1. Send Message");
            System.out.println("2. Stored Messages");
            System.out.println("3. Search by Recipient");
            System.out.println("4. Search by Message ID");
            System.out.println("5. Delete by Hash");
            System.out.println("6. Display Report");
            System.out.println("7. Read File");
            System.out.println("8. Exit");
            System.out.print("Choose: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1 -> sendMessage();
                case 2 -> showStored();
                case 3 -> searchRecipient();
                case 4 -> searchID();
                case 5 -> deleteHash();
                case 6 -> report();
                case 7 -> readFile();
                case 8 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice");
            }

        } while (choice != 8);

        input.close();
    }

    // ================= SEND MESSAGE =================
    public void sendMessage() {

        System.out.print("Enter Message ID: ");
        String id = input.nextLine();

        System.out.print("Sender: ");
        String sender = input.nextLine();

        System.out.print("Recipient: ");
        String recipient = input.nextLine();

        System.out.print("Message: ");
        String text = input.nextLine();

        MessageData msg = new MessageData(id, sender, recipient, text);

        sentMessages.add(msg);
        storedMessages.add(msg);

        messageIDs.add(id);
        messageHashes.add(msg.hash);

        System.out.println("Message sent!");
    }

    // ================= STORED =================
    public void showStored() {

        System.out.println("\n--- STORED MESSAGES ---");

        if (storedMessages.isEmpty()) {
            System.out.println("No stored messages.");
            return;
        }

        for (MessageData m : storedMessages) {
            System.out.println(m);
        }
    }

    // ================= SEARCH RECIPIENT =================
    public void searchRecipient() {

        System.out.print("Enter recipient: ");
        String rec = input.nextLine();

        boolean found = false;

        for (MessageData m : sentMessages) {
            if (m.recipient.equalsIgnoreCase(rec)) {
                System.out.println(m);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No messages found.");
        }
    }

    // ================= SEARCH ID =================
    public void searchID() {

        System.out.print("Enter Message ID: ");
        String id = input.nextLine();

        for (MessageData m : sentMessages) {
            if (m.id.equals(id)) {
                System.out.println(m);
                return;
            }
        }

        System.out.println("Message not found.");
    }

    // ================= DELETE BY HASH =================
    public void deleteHash() {

        System.out.print("Enter hash: ");
        String hash = input.nextLine();

        Iterator<MessageData> it = storedMessages.iterator();

        while (it.hasNext()) {
            MessageData m = it.next();

            if (m.hash.equals(hash)) {
                it.remove();
                disregardedMessages.add(m);
                System.out.println("Deleted and moved to disregarded.");
                return;
            }
        }

        System.out.println("Hash not found.");
    }

    // ================= REPORT =================
    public void report() {

        if (sentMessages.isEmpty()) {
            System.out.println("No messages.");
            return;
        }

        MessageData longest = sentMessages.get(0);

        for (MessageData m : sentMessages) {
            if (m.text.length() > longest.text.length()) {
                longest = m;
            }
        }

        System.out.println("\n===== REPORT =====");
        System.out.println("Sent Messages: " + sentMessages.size());
        System.out.println("Stored Messages: " + storedMessages.size());
        System.out.println("Disregarded Messages: " + disregardedMessages.size());
        System.out.println("Longest Message: " + longest.text);
    }

    // ================= FILE READER =================
    public void readFile() {

        System.out.println("\n--- Reading messages.txt ---");

        try (BufferedReader br = new BufferedReader(new FileReader("messages.txt"))) {

            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

        } catch (Exception e) {
            System.out.println("File error or file not found.");
        }
    }
}

// ================= MESSAGE CLASS =================
class MessageData {

    String id;
    String sender;
    String recipient;
    String text;
    String hash;

    public MessageData(String id, String sender, String recipient, String text) {
        this.id = id;
        this.sender = sender;
        this.recipient = recipient;
        this.text = text;
        this.hash = Integer.toHexString((id + text).hashCode());
    }

    @Override
    public String toString() {
        return "ID: " + id +
               " | From: " + sender +
               " | To: " + recipient +
               " | Msg: " + text +
               " | Hash: " + hash;
    }
}
