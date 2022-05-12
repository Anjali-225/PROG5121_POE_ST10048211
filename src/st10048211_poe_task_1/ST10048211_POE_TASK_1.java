/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package st10048211_poe_task_1;

import java.util.Scanner;

/**
 *
 * @author anjali - ST10048211
 * 
 * // Code Attribution
 * // Used This playlist to setup Github and the Unit Tests
 * // https://www.youtube.com/watch?v=1Pa15vDWG-8&list=PL480DYS-b_kfHSYf2yzLgto_mwDr_U-Q6&index=8
 * 
 * // Java Programming Textbook - Ninth Edition 
 * // Author: Joyce Farrell
 * 
 */

public class ST10048211_POE_TASK_1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        // Instantiating the Scanner class. Called it inputDevice
        Scanner inputDevice = new Scanner(System.in);
        
        // Instantiating the Login class. Called it login
        Login login = new Login();
        
        String username_register;
        String password_register;
        String firstName_register;
        String lastName_register;
        String username_login;
        String password_login;
        
        // Registering user. Prompts the user for username, password, firstname and lastname.
        // Stored it in its respective variables
        // if one of them dont meet the criteria then it repeats again
        // Once the username and password dont meet the criteria then You are directed to the login prompts
        System.out.println("Welcome to the Register Page \n------------------------------------------");
        
        do {
            System.out.print("Enter a Username: ");
            username_register = inputDevice.next();

            System.out.print("Enter a Password: ");
            password_register = inputDevice.next();

            System.out.print("Enter your First Name: ");
            firstName_register = inputDevice.next();

            System.out.print("Enter your Last Name: ");
            lastName_register = inputDevice.next();
            
            login.registerUser(username_register, password_register);
            
        } while ((login.checkUserName(username_register) == false) || (login.checkPasswordComplexity(password_register) == false));  
        
        // Once the Criteria is met in the register page, come to Login Page
        // Ask user for login details (Username, Password)
        // Continues until username and password matched with the register details.
        // Then will display its respective message.
        
        System.out.println("------------------------------------------\nWelcome to the Login Page\n------------------------------------------");
        
         do {
            System.out.print("Username: ");
            username_login = inputDevice.next();

            System.out.print("Password: ");
            password_login = inputDevice.next();

            login.returnLoginStatus(username_register, password_register, username_login, password_login, firstName_register, lastName_register);
            
        } while (login.loginUser(username_register, password_register, username_login, password_login) == false);        
        
    } // main()    
    
} // class
