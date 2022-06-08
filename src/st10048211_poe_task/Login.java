/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package st10048211_poe_task;

/**
 *
 * @author anjali - ST10048211
 *
 * CODE ATTRIBUTION: 
 * // Used This playlist to setup Github and the Unit Tests //
 * // https://www.youtube.com/watch?v=1Pa15vDWG-8&list=PL480DYS-b_kfHSYf2yzLgto_mwDr_U-Q6&index=8
 *
 */
// -------------------------------------POE TASK 1------------------------------------------------------------
public class Login {
    /* 
        This method checkUserName(),with 1 parameter, ensures that any username contains an underscore(_)
        and is no more than 5 characters long.
     */
    public boolean checkUserName(String pUserName) {
        if (pUserName.contains("_") && pUserName.length() <= 5) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * This method checkPasswordComplexity(), with 1 parameter, ensures that password meet the following password complexity
     * rules, the password must be: 
     * - At least eight characters long.
     * - Contain a capital letter 
     * - Contain a number 
     * - Contain a special character. 
     *
     * // CODE ATTRIBUTION: // The idea of this method comes from DelftStack 
     * // https://www.delftstack.com/howto/java/password-checker-java/ 
     * // Created: January-20, 2022 | Updated: March-29, 2022
     */
    public boolean checkPasswordComplexity(String pPassword) {
        int uppercaseCounter = 0;
        int lowercaseCounter = 0;
        int digitCounter = 0;
        int specialCounter = 0;

        for (int i = 0; i < pPassword.length(); i++) {
            char c = pPassword.charAt(i);

            if (Character.isUpperCase(c)) {
                uppercaseCounter++;
            } else if (Character.isLowerCase(c)) {
                lowercaseCounter++;
            } else if (Character.isDigit(c)) {
                digitCounter++;
            } else {
                specialCounter++; //~`!@#$%^&*()_+-=[]{};'\:"|,./<>?
            }
        }

        if ((pPassword.length() >= 8) && (uppercaseCounter != 0) && (lowercaseCounter != 0) && (specialCounter != 0)) {
            return true;
        } else {
            return false;
        }
    }

    /* 
        This method registerUser(), with 2 parameter, returns the necessary registration messaging indicating if:
        - The username is incorrectly formatted
        - The password doesn't meet the complexity requirements
        - The 2 above conditions have been met and the user has been registered successfully    
     */
    public void registerUser(String pUserName, String pPassword) {
        if (checkUserName(pUserName) == true) {
            System.out.println("\nUser Name successfully captured!");
        } else {
            System.out.println("\nUser Name is not correctly formatted, "
                    + "please ensure that your username contains an underscore(_)"
                    + " and is not more than 5 characters in length");
        }

        if (checkPasswordComplexity(pPassword) == true) {
            System.out.println("Password successfully captured!");
        } else {
            System.out.println("Password is not correctly formatted, "
                    + "please ensure the that password contains at least 8 characters,"
                    + " a capital letter , a number and a special character.\n");
        }

        if ((checkUserName(pUserName) == true) && (checkPasswordComplexity(pPassword) == true)) {
            System.out.println("\nThe User has SUCCESSFULLY been registered!\n");
        } else {
            System.out.println("Please try again!\n");
        }
    }

    /* 
        This method loginUser(), with 4 parameter, verifies that the login details entered matches the 
        login details stored when the user registers.    
     */
    public boolean loginUser(String pUserNameRegister, String pPasswordRegister, String pUsernameLogin, String pPasswordLogin) {
        if ((pUsernameLogin.equals(pUserNameRegister)) && (pPasswordLogin.equals(pPasswordRegister))) {
            return true;
        } else {
            return false;
        }
    }

    /* 
        This method returnLoginStatus(), with 6 parameter, returns the necessary messaging for:
        - A successful login
        - A failed login
    
        // CODE ATTRIBUTION:
        // Captilize the first letter of a string:
        // https://stackoverflow.com/questions/3904579/how-to-capitalize-the-first-letter-of-a-string-in-java
        // Author Name: jorgesys
        // Author Link: https://stackoverflow.com/users/250260/jorgesys    
     */
    public void returnLoginStatus(String pUserNameRegister, String pPasswordRegister, String pUsernameLogin, String pPasswordLogin, String pFirstName, String pLastName) {               
        pFirstName = pFirstName.substring(0,1).toUpperCase() + pFirstName.substring(1).toLowerCase();
        pLastName = pLastName.substring(0,1).toUpperCase() + pLastName.substring(1).toLowerCase();
        
        if (loginUser(pUserNameRegister, pPasswordRegister, pUsernameLogin, pPasswordLogin)) {
            System.out.println("\nWelcome " + pFirstName + " " + pLastName + ", it is great to see you!!");
        } else {
            System.out.println("\nInvalid Credentials!!! Login Failed, Please try again! ");
        }
    }

} // class
