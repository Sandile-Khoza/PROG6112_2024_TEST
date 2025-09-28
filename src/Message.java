
import java.util.Random;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lab_services_student
 */
public class Message {    

    static boolean checkRecipientCell(String recipient) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    
    private String messageID;
    private String recipient;
    private String messageText;
    private String messageHash;
    private static int messageCount = 0;
  
//Constructor
public Message (String recipient, String messageText){
    this.messageID = generateMessageID();
    this.recipient = recipient;
    this.messageText = messageText;
    this.messageHash = generateMessageHash();
    messageCount++;
}
private String generateMessageID(){
    Random rand = new Random();
    long id = 1000000000L + (long) (rand.nextDouble() * 8999999999L);
    return String.valueOf(id);
}
//method:Boolean CheckMessageID that checks is message is no more than 10 characters.
public boolean checkMessageID(){
    return messageID.length() <=10;    
}
private String generateMessageHash() {
    return Integer.toHexString(messageText.hashCode());
}
public String displayMessageDetails(){
    return "MessageID: " + messageID + 
            "Message Hash: " + messageHash + 
           "Recipient: " + recipient + 
           " Message: " + messageText;
}
public static int getMessageCount() {
    return messageCount;
}

    String getMessageID() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    String getMessageHash() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
