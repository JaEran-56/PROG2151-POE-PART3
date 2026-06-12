/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package LoginTest;
                                                                    
import com.mycompany.loginclass.LoginClass;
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
public class LoginAndRegistrationUnitTesting {
    
    public LoginAndRegistrationUnitTesting() {
    }
    
//Username test
    @Test
    public void testcheckUsernameCorrectlyFormatted() {
        String username = ("kyl_1");
        assertTrue(username.length() <= 5 && username.contains("_"));
    }
        
    @Test
    public void testcheckUsernameNotCorrectlyFormatted() {
        String username = ("kyle!!!!!!!!");
        assertFalse(username.length() <= 5 && username.contains("_"));
    }
        
//Password test
    @Test
    public void testcheckValidPassword() {
        String password = ("Ch&&sec@ke9!");
        boolean hasUppercase = !password.equals(password.toLowerCase());
        boolean hasNumber = password.matches(".*[0-9].*");
        boolean hasSpecial = password.matches(".*[#@!$%#@&&].*");
        assertTrue(password.length() >= 8 && hasUppercase && hasNumber && hasSpecial);
    }
    
    @Test
    public void testcheckInvalidPassword() {
        String password = ("password");
        boolean hasUppercase = !password.equals(password.toLowerCase());
        boolean hasNumber = password.matches(".*[0-9].*");
        boolean hasSpecial = password.matches(".*[#@!$%&#@&].*");
        assertFalse(password.length() >= 8 && hasUppercase && hasNumber && hasSpecial);
    }
    
//Cellphone number test
    @Test
    public void testcheckValidCellPhoneNumber() {
        String cellphonenumber = ("+27838968976");
        assertTrue(cellphonenumber.startsWith("+27") && cellphonenumber.length() == 12);
    }
    
    @Test
    public void testcheckInvalidCellPhoneNumber() {
        String cellphonenumber = ("08966553");
        assertFalse(cellphonenumber.startsWith("+27") && cellphonenumber.length() == 12);
    }
    
    LoginClass lc = new LoginClass();
    
    //Login testing
    @Test
    public void testLoginSuccessful() {
        assertTrue(lc.loginUser("Jaer_", "Dkr20#26"));
    }
    
    @Test
    public void testLoginUnsuccessful() {
        assertFalse(lc.loginUser("wrongUser", "wrongPass"));
    }
    
    //Username correctly formatted
    @Test
    public void testUsernameCorrectlyFormatted() {
        assertTrue(lc.checkUserName("Jaer_"));//has an underscore and at least 5 characters in length
    }
    //Username does not meet requirements
    @Test
    public void testUserNameIncorrectlyFormatted() {
        assertFalse(lc.checkUserName("kyle!!!!!!!!"));//has no underscore and is not at least 5 characers in length
    }
    
    //Password correctly formatted and meets complexity requirements
    @Test
    public void testPasswordMeetsComplexity() {
        assertTrue(lc.checkPasswordComplexity("Dkr20#26"));//is at least 8 chracters long and has a capital letter, a number, and a special character
    }
    //Password does not meet cmplexity requirements
    @Test
    public void testPasswordDoesNotMeetComplexity() {
        assertFalse(lc.checkPasswordComplexity("password"));//has no capital letter, number, nor aspecial character and is not at least 8 chracters long
    }
    //Cell phone number correctly formatted
    @Test
    public void testcheckCellPhoneNumberCorrectlyFormmatted() {
        assertTrue(lc.checkCellPhoneNumber("+27831245679"));//has the international country code and is 12 characters in length
    }
    
    //Cell phone number is not correctly formatted
    @Test
    public void testcheckCellPhoneNumberIncorrectlyFormatted() {
        assertFalse(lc.checkCellPhoneNumber("0831245679"));//has no international country code and is not 12 characters in length
    }
}
        
    
    
