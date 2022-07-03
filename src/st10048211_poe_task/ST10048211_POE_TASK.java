/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package st10048211_poe_task;

import java.util.Scanner;
import javax.swing.JOptionPane;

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

public class ST10048211_POE_TASK {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
// -------------------------------------POE TASK 1------------------------------------------------------------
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
        
// -------------------------------------END OF POE TASK 1-----------------------------------------------------

// -------------------------------------POE TASK 2 & POE Task 3-----------------------------------------------
         
// Methods now will be coming out of the TaskAndReport_P3 class For Part 3
// PART 2 CODE WILL BE COMMENTED LIKE THIS //** 'text' 
        //**// Instantiating the Task class. Called it task
        //** Task task = new Task(); 
        
        // Instantiating the TaskAndReport_P3 Class for Part 3
        TaskAndReport_P3 taskAndReport_P3 = new TaskAndReport_P3();
        
        // Display a welcome message once the user is logged in
        String registeredFirstName = firstName_register.substring(0,1).toUpperCase() + firstName_register.substring(1).toLowerCase();
        JOptionPane.showMessageDialog(null, "Hello "+ registeredFirstName + "\nWelcome to EasyKanban","Welcome", JOptionPane.INFORMATION_MESSAGE);
        
        // declare a variable to store the user input from the OptionSelectionMenu()
        int optionSelection;
        optionSelection = OptionSelectionMenu();
        
        // In order for the application to continue running until the user wants to quit (select option 3), I used a while loop
        while (optionSelection != 3) {
            // If Option 1 is selected then TaskDetails() method from class Task is called
            // Once its done the Option menu is displayed, for the next option 
            // If Option 2 is selected then ShowReportsMenu() method from class Task is Called 
            // - Note--This was the option whose feature was coming soon in TASK 2!
            // the Option menu is displayed once again, for the next option 
            // If the user did not select between 1,2 and 3, a error message is diplayed saying invalid 
            // the Option menu is displayed once again, to put a correct option
            // Once the user selects 3 the program will quit and a goodbye message will be displayed
            
            if (optionSelection == 1) {
                //** task.TaskDetails();
                taskAndReport_P3.TaskDetails();
                optionSelection = OptionSelectionMenu(); //Option 1 Menu
            } else if (optionSelection == 2) {
                //**JOptionPane.showMessageDialog(null, "Coming soon!\nThis feature is under development!","Coming Soon", JOptionPane.INFORMATION_MESSAGE);
                taskAndReport_P3.ShowReportMenu();
                optionSelection = OptionSelectionMenu(); //Option 1 Menu
            } else if ((optionSelection != 1) || (optionSelection != 2) || (optionSelection != 3)) {
                JOptionPane.showMessageDialog(null, "Please select a valid option!","ERROR",  JOptionPane.ERROR_MESSAGE);
                optionSelection = OptionSelectionMenu(); //Option 1 Menu
            }
        }
        
        // Thank you message displayed once the user quits (selects option 3)
        JOptionPane.showMessageDialog(null, "Thank you for using EasyKanban! Have a great day!");
        
    } // main()   
    
    /* 
        This method OptionSelectionMenu(), shows the option menu and captures the user input which is a String, converts it to int and returns it
     */
    public static int OptionSelectionMenu() { //Option 1 Menu
        String strOptionSelection = JOptionPane.showInputDialog(null, "Select an option from the menu below:\n"
                + "1. Add Tasks\n"
                + "2. Show Report\n"
                + "3. Quit");

        int optionSelection = Integer.parseInt(strOptionSelection);

        return optionSelection;

    }
// -------------------------------------END OF POE TASK 2 & POE Task 3-----------------------------------------------------    
} // class
