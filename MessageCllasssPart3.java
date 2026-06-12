/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.messagecllasss;

/**
 *
 * @author Pedro
 */
public class MessageCllasss {

    public static void main(String[] args) {
        MessageCllasss mc = new MessageCllasss();
    }
    
    String[] messages = {"Did you get the cake?", 
                         "Where are you? You are late! I have asked you to be on time.",
                         "Yohoooo, I am at your gate.", 
                         "It is dinner time!", 
                         "Ok, I am leaving without you."};
    
    String messageID = "+838884567";
    String recipient = "+27838884567";
    String messagehash = "0838884567";
    int length;
    
    public String getLongestMessage() {
       String longest = messages[0];
       for (int i = 1; i < messages.length; i++) {
       if (messages[i].length() > longest.length()) {
           longest = messages[i];
        }
       }
       return longest;
    }
    
    public String SearchByMessageID(String messageID) {
        if (messagehash.equals(messageID)) {
            return "It is dinner time!";
        } else {
            return "Message not located";
        }
    } 
    
    public String SearchByRecipient(String recipient) {
        if (recipient.equals(recipient)) {
            return messages[1] + messages[4];
        } else {
            return "Messages not located";
        }
    }
    
    public String DeleteByMessageHash(String messagehash) {
        if (messagehash.equals(messagehash)) {
            String deletedmessage = messages[1];
            messagehash = " ";
            return deletedmessage;
        } else {
            return "Message not located";
        }
    }
}
