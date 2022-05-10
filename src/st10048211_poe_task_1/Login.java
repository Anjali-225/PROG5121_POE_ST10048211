/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package st10048211_poe_task_1;

/**
 *
 * @author anjali
 */
public class Login {
     public boolean checkUserName(String pUserName) {
        if (pUserName.contains("_") && pUserName.length() <= 5) {
            return true;
        } else {
            return false;
        }
    }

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

    public boolean loginUser(String pUserNameRegister, String pPasswordRegister, String pUsernameLogin, String pPasswordLogin) {
        // This method verifies that the login details have matched when user register details match to the login details
        if ((pUsernameLogin.equals(pUserNameRegister)) && (pPasswordLogin.equals(pPasswordRegister)))  {
            return true;
        } else {
        return false;
        }
    }

    public void returnLoginStatus(String pUserNameRegister, String pPasswordRegister, String pUsernameLogin, String pPasswordLogin, String pFirstName, String pLastName) {
        if (loginUser(pUserNameRegister, pPasswordRegister, pUsernameLogin, pPasswordLogin)) {
            System.out.println("\nWelcome " + pFirstName + " " + pLastName + ", it is great to see you!!");
            
        } else {
            System.out.println("\nInvalid Credentials!!! Login Failed, Please try again! ");
        }
    }

}
