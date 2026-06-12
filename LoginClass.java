/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.loginclass;

/**
 *
 * @author Pedro
 */

public class LoginClass {
    public static void main(String[] args) {
        LoginClass lc = new LoginClass();
    }
 //Declaration of data types and stored information
    private String storedUsername = "Jaer_";
    private String storedPassword = "Dkr20#26";
    private String storedCellphonenumber = "+27831245679";
    
    //Checkiing username validity
    public boolean checkUserName(String username) {
         return username.contains("_") && username.length() <= 5;
    }
    
    //Checking password validity
    public boolean checkPasswordComplexity(String password) {
        boolean hasUppercase = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;
        
        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
             hasUppercase = true;
         } else if (Character.isDigit(c)) {
             hasNumber = true;
         } else if (!Character.isLetterOrDigit(c)) {
             hasSpecial = true;
         }
        }
        return hasUppercase && hasNumber && hasSpecial;
    }
     
    //Checking celphone number validity
    public boolean checkCellPhoneNumber(String cellphonenumber) {
       return cellphonenumber.startsWith("+27") && cellphonenumber.length() == 12;
    }
    
    public String registerUser(String username, String password, String cellphonennumber) {
        if (!checkUserName(username)) {
            return "Username is incorrectly formatted.";
        }
        if (!checkPasswordComplexity(password)) {
            return "Password does not meet complexity requirements.";
        }
        
        storedUsername = username;
        storedPassword = password;
        
        return "User registered successfully.";
    }
    
    public boolean loginUser(String username, String password) {
        return username.equals(storedUsername) && password.equals(storedPassword);
    }
    
    public String returnLoginStatus(boolean loginSuccess) {
        if (loginSuccess) {
             return "Login successful.";
        } else {
           return "Login failed.";
        }
    }
}