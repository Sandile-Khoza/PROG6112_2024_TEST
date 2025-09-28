

import login.Login;


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lab_services_student
 */

import java.util.ArrayList;
import java.util.Scanner;
import javax.swing.JOptionPane;

public class Chat {
    @SuppressWarnings("empty-statement")
    public static void main (String[] args) {
    Scanner scanner = new Scanner(System.in);

    //Variables
    String firstName, lastName, username, password, phoneNumber;
    int totalMessagesSent = 0;
    ArrayList<Message> sentMessages = new ArrayList<>();

    System.out.print("Enter Your Name: ");
    firstName = scanner.nextLine();

    System.out.print("Enter Your Last Name: ");
    lastName = scanner.nextLine();

   //Ask for a Valid User
    while (true) {
    System.out.print("Enter your username: ");
    username = scanner.nextLine();
    
 if (Login.checkUserName(username)) {
    System.out.println("Username successfully created.");
    break;
 } else {
    System.out.println("Username is not correctly formatted. It must contain an underscore and be no more than 5 characters.");
 }
 }

//Ask for a Valid Password
while (true) {
    System.out.print("Enter your password: ");
    password = scanner.nextLine();

if (Login.checkPasswordComplexity(password)) {
    System.out.println("Password successfully captured.");
     break;
     
} else {
    System.out.println("Password is not correctly formatted. It must have at least 8 characters, a capital letter, a number, and a special character.");
  }
        }

// Ask for a valid phone Number
while (true) {
    System.out.print("Enter your phone number (start with +27): ");
    phoneNumber = scanner.nextLine();

if (Login.checkPhoneNumber(phoneNumber)) {
    System.out.println("Cellphone number successfully added.");
     break;
} else {
     System.out.println("Invalid phone number. It must start with +27 and be 12 characters.");
}
}

    System.out.println(Login.registerUser(firstName, lastName, username, password, phoneNumber));

    boolean isLoggedIn = Login.loginUser(username, password);
    System.out.println(Login.returnLoginStatus(isLoggedIn, firstName, lastName));

if (!isLoggedIn) {
    System.out.println("Exiting program.");
    return;
}
//-----------QuickChat Menu ------
JOptionPane.showMessageDialog(null, "welcome to QuickChat. ");

int messageLimit = Integer.parseInt(JOptionPane.showInputDialog("How many messages would you like to send: "));

while  (true) {
    String menu = "Choose an option:\n1) Send Message\n2) Show recently sent messages/n3) Quit";
    int choice = Integer.parseInt(JOptionPane.showInputDialog(menu));
    
switch (choice) {
                case 1:
                    if (totalMessagesSent >= messageLimit) {
                        JOptionPane.showMessageDialog(null, "Message limit reached.");
                        break;
                    }

                    String recipient = JOptionPane.showInputDialog("Enter recipient number (start with +): ");
                    while (!Message.checkRecipientCell(recipient)) {
                        recipient = JOptionPane.showInputDialog("Invalid number. Must start with '+' and be max 10 characters.");
                    }

                    String text = JOptionPane.showInputDialog("Enter message text:");
                    Message msg = new Message(recipient, text);
                    sentMessages.add(msg);
                    totalMessagesSent++;

                    JOptionPane.showMessageDialog(null, msg.displayMessageDetails(), "Message Sent", JOptionPane.INFORMATION_MESSAGE);

                    if (totalMessagesSent == messageLimit) {
                        JOptionPane.showMessageDialog(null, "All messages sent. Total: " + totalMessagesSent);
                    }
                    break;

                case 2:
                    JOptionPane.showMessageDialog(null, "Coming Soon");
                    break;

                case 3:
                    JOptionPane.showMessageDialog(null, "Total messages sent: " + totalMessagesSent);
                    System.exit(0);
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Invalid option");
            }
        }
    }
}
