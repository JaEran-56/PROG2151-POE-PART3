/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
import com.mycompany.messagecllasss.MessageCllasss;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Pedro
 */
public class Part3UnitTesting {
    MessageCllasss message = new MessageCllasss();
    private Object messages;
    
    public Part3UnitTesting() { 
    }
    
     @Test
    public void TestSentMessagesArray() {
        String[] messages = new String[5];
        messages[0] = "Did you get the cake?";
        messages[1] = "Where are you? You are late! I have asked you to be on time.";
        messages[2] = "Yohoooo, I am at your gate.";
        messages[3] = "It is dinner time!";
        messages[4] = "Ok, I am leaving without you.";
    }
    
    @Test
    public void TestDisplayLongestMessage() {
        String messages = message.getLongestMessage();
        assertEquals("Where are you? You are late! I have asked you to be on time.", messages);
    }
    
    @Test
    public void TestSearchForMessageID() {
        String result = message.SearchByMessageID("0838884567");
        assertEquals("It is dinner time!", result);
    }
    
    @Test
    public void TestSearchByRecipient() {
        String recipient = message.SearchByRecipient("+27838884567");
        assertTrue(recipient.contains("Where are you? You are late! I have asked you to be on time."));
        assertTrue(recipient.contains("Ok, I am leaving without you."));
    }
    
    @Test
    public void TestDeleteByMessageHash() {
        String result = message.DeleteByMessageHash("0838884567");
        asssertEquals("Where are you? you are late! I have asked you to be on time.", result);
        
        String locate = message.SearchByMessageID("0838884567");
        assertEquals("Message not found", locate);
    }
    
    @Test
    public void TestDisplayReport() {
       String reports =
            "Recipient: +27834557896\n" +
            "Message: Did you get the cake?\n" +
            "Message Hash: 0838884567";

        assertTrue(reports.contains("Recipient"));
        assertTrue(reports.contains("Message"));
        assertTrue(reports.contains("Message Hash"));
    }

    private void asssertEquals(String where_are_you_you_are_late_I_have_asked_y, String result) {
    }
}
