/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.registrationaccount;

/**
 *
 * @author Student
 */
class Message {
    
    private String messageID;
    private String recipient;
    private String message;

    //  STORAGE 
    public static Message[] messages = new Message[100];
    public static int count = 0;

    // Constructor
    public Message(String messageID, String recipient, String message) {
        this.messageID = messageID;
        this.recipient = recipient;
        this.message = message;
    }

    //  TEST DATA 
    public static void loadTestData() {

        messages[count++] = new Message("1", "+27834557896",
                "Did you get the cake?");

        messages[count++] = new Message("2", "+27838884567",
                "Where are you? You are late! I have asked you to be on time.");

        messages[count++] = new Message("3", "+27834484567",
                "It is dinner time!");

        messages[count++] = new Message("4", "+27834484567",
                "Yohoooo, I am at your gate.");

        messages[count++] = new Message("5", "+27838884567",
                "Ok, I am leaving without you.");
    }

    // SEND 
    public String sendMessage(String action) {

        if (action.equals("1") || action.equalsIgnoreCase("send")) {
            return "Message sent successfully";
        } 
        else if (action.equals("2") || action.equalsIgnoreCase("store")) {
            return "Message stored successfully";
        } 
        else if (action.equals("3") || action.equalsIgnoreCase("discard")) {
            return "Message discarded";
        } 
        else {
            return "Invalid action";
        }
    }

    // ADD MESSAGE 
    public static void addMessage(String id, String recipient, String text) {
        messages[count++] = new Message(id, recipient, text);
    }

    //  VALIDATION 
    public boolean checkMessageID() {
        return messageID != null && messageID.length() <= 10;
    }

    //  MESSAGE HASH 
    public String createMessageHash() {
        String[] words = message.split(" ");
        return messageID + ":" + recipient + ":" + words[0] + "_" + words[words.length - 1];
    }

    // LONGEST MESSAGE 
    public static String getLongestMessage() {

        String longest = "";

        for (int i = 0; i < count; i++) {
            if (messages[i].message.length() > longest.length()) {
                longest = messages[i].message;
            }
        }

        return longest;
    }

    //SEARCH BY ID
    public static String searchByID(String id) {

        for (int i = 0; i < count; i++) {
            if (messages[i].messageID.equals(id)) {
                return messages[i].message;
            }
        }

        return "Message not found";
    }

    //  SEARCH BY RECIPIENT 
    public static String searchByRecipient(String recipient) {

        String result = "";

        for (int i = 0; i < count; i++) {
            if (messages[i].recipient.equals(recipient)) {
                result += messages[i].message + "\n";
            }
        }

        return result.isEmpty() ? "No messages found" : result.trim();
    }

    //  DELETE BY HASH 
    public static String deleteByHash(String hash) {

        for (int i = 0; i < count; i++) {

            if (messages[i].createMessageHash().equals(hash)) {

                String deleted = messages[i].message;

                for (int j = i; j < count - 1; j++) {
                    messages[j] = messages[j + 1];
                }

                count--;

                return "Message: \"" + deleted + "\" successfully deleted";
            }
        }

        return "Message not found";
    }

    // DISPLAY REPORT 
    public static String displayReport() {

        String report = "";

        for (int i = 0; i < count; i++) {
            report += "ID: " + messages[i].messageID
                    + " | Recipient: " + messages[i].recipient
                    + " | Message: " + messages[i].message
                    + " | Hash: " + messages[i].createMessageHash()
                    + "\n";
        }

        return report.trim();
    }

    // GETTERS 
    public String getMessageID() {
        return messageID;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }
}
    



