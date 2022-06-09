/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package st10048211_poe_task; // LoginTest

import st10048211_poe_task.Login;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
/**
 *
 * @author anjali - ST10048211
 *
 * CODE ATTRIBUTION: // For all the tests below, idea from Stack Overflow //
 * https://stackoverflow.com/questions/40278040/junit-test-if-else-case //
 * Author Name: developer // Author Link:
 * https://stackoverflow.com/users/4385895/developer
 * 
 */
// -------------------------------------POE TASK 1 TESTING------------------------------------------------------------
public class LoginTest {

    // Instantiating the Login class. Called it login
    Login login = new Login();

    /**
     * Test of the If part of checkUserName method, of class Login. Uses the
     * assertTrue() and assertEquals() method
     */
    @Test
    public void testCheckUserNameIf() {
        String pUserName = "kyl_1";

        assertTrue(login.checkUserName(pUserName));

        boolean expResult = true;
        boolean result = login.checkUserName(pUserName);

        // checks that both boolean values are true to print the message
        if (expResult == result) {
            assertEquals(expResult, result);
            System.out.println("User Name successfully captured!");
        }
    }

    /**
     * Test of the Else part of checkUserName method, of class Login. Uses the
     * assertFalse() and assertEquals() method
     */
    @Test
    public void testCheckUserNameElse() {
        String pUserName = "kyle!!!!!!!!";

        assertFalse(login.checkUserName(pUserName));

        boolean expResult = false;
        boolean result = login.checkUserName(pUserName);

        // checks that both boolean values are false to print the message
        if (expResult == result) {
            assertEquals(expResult, result);
            System.out.println("User Name is not correctly formatted, "
                    + "please ensure that your username contains an underscore(_)"
                    + " and is not more than 5 characters in length");
        }
    }

    /**
     * Test of the If part of checkPasswordComplexity method, of class Login.
     * Uses the assertTrue() and assertEquals() method
     */
    @Test
    public void testCheckPasswordComplexityIf() {
        String pPassword = "Ch&&sec@ke99";

        assertTrue(login.checkPasswordComplexity(pPassword));

        boolean expResult = true;
        boolean result = login.checkPasswordComplexity(pPassword);

        // checks that both boolean values are true to print the message
        if (expResult == result) {
            assertEquals(expResult, result);
            System.out.println("Password successfully captured!");
        }
    }

    /**
     * Test of the Else part of checkPasswordComplexity method, of class Login.
     * Uses the assertFalse() and assertEquals() method
     */
    @Test
    public void testCheckPasswordComplexityElse() {
        String pPassword = "password";

        assertFalse(login.checkPasswordComplexity(pPassword));

        boolean expResult = false;
        boolean result = login.checkPasswordComplexity(pPassword);

        // checks that both boolean values are false to print the message
        if (expResult == result) {
            assertEquals(expResult, result);
            System.out.println("Password is not correctly formatted, "
                    + "please ensure the that password contains at least 8 characters,"
                    + " a capital letter , a number and a special character.\n");
        }
    }

    /**
     * Test of the If part of the loginUser method, of class Login. Uses the
     * assertTrue() and assertEquals() method
     */
    @Test
    public void testLoginUserIf() {
        String pUserNameRegister = "kyl_1";
        String pPasswordRegister = "Ch&&sec@ke99";
        String pUsernameLogin = "kyl_1";
        String pPasswordLogin = "Ch&&sec@ke99";

        assertTrue(login.loginUser(pUserNameRegister, pPasswordRegister, pUsernameLogin, pPasswordLogin));

        boolean expResult = true;
        boolean result = login.loginUser(pUserNameRegister, pPasswordRegister, pUsernameLogin, pPasswordLogin);

        // checks that both boolean values are true to print the message
        if (expResult == result) {
            assertEquals(expResult, result);
            System.out.println("\nWelcome <user first name> ,<user last name>. It is great to see you!!");
        }
    }

    /**
     * Test of the Else part of the loginUser method, of class Login. Uses the
     * assertFalse() and assertEquals() method
     */
    @Test
    public void testLoginUserElse() {
        String pUserNameRegister = "kyle!!!!!!!!";
        String pPasswordRegister = "password";
        String pUsernameLogin = "kyl_1";
        String pPasswordLogin = "Ch&&sec@ke99";

        assertFalse(login.loginUser(pUserNameRegister, pPasswordRegister, pUsernameLogin, pPasswordLogin));

        boolean expResult = false;
        boolean result = login.loginUser(pUserNameRegister, pPasswordRegister, pUsernameLogin, pPasswordLogin);

        // checks that both boolean values are false to print the message
        if (expResult == result) {
            assertEquals(expResult, result);
            System.out.println("\nInvalid Credentials!!! Login Failed, Please try again! ");
        }
    }

} // class
