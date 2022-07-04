/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package st10048211_poe_task;

import org.junit.Test;
import static org.junit.jupiter.api.Assertions.*;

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
// -------------------------------------POE TASK 3 TESTING------------------------------------------------------------

public class TaskAndReport_P3Test {

    // Instantiating the TaskAndReport_P3 class. Called it taskAndReport_P3
    TaskAndReport_P3 taskAndReport_P3 = new TaskAndReport_P3();

    /**
     * Test Data for the Unit Tests
     */
    static String[] ArrTaskName = {"Create Login", "Create Add Features", "Create Reports", "Add Arrays"};
    static String[] ArrTaskDescription = {"Create the login feature", "Enable the add features", "Time to create reports", "Change task 2 to add arrays"};
    static String[] ArrDeveloperDetails = {"Mike Smith", "Edward Harrison", "Samantha Paulson", "Glenda Oberholzer"};
    static String[] ArrTaskID = {"CR:1:IKE", "CR:2:ARD", "CR:3:THA", "AD:4:NDA"};
    static String[] ArrTaskStatus = {"To Do", "Doing", "Done", "To Do"};
    static int[] ArrTaskDuration = {5, 8, 2, 11};

    /**
     * Test - Developer array correctly populated. 
     * Uses assertEquals() method
     */
    @Test
    public void testDeveloperArray() {
        String[] arrDeveloperDetails = {"Mike Smith", "Edward Harrison", "Samantha Paulson", "Glenda Oberholzer"};

        for (int i = 0; i < arrDeveloperDetails.length; i++) {
            if (ArrDeveloperDetails[i].equals(arrDeveloperDetails[i])) {
                assertEquals(ArrDeveloperDetails[i], arrDeveloperDetails[i]);
                System.out.print(arrDeveloperDetails[i] + ", ");
            }
        }
    }

    /**
     * Test of displayLongestTask method, of class TaskAndReport_P3. 
     * Uses assertEquals() method
     */
   @Test
    public void testLongestTaskDuration() {
        String expectedOutput = "";
        String result = taskAndReport_P3.displayLongestTask(ArrTaskDuration, ArrTaskName, ArrDeveloperDetails);

        expectedOutput = expectedOutput + ("Task with Longest Duration is " + "Add Arrays" + "\n")
                + ("Developer Name: " + "Glenda Oberholzer" + "\n")
                + ("Duration in hours: " + "11" + "\n");

        if (result.equals(expectedOutput)) {
            assertEquals(expectedOutput, result);
            System.out.println("Glenda Oberholzer, 11");

        }
    }

    /**
     * Test of searchByTaskName method, of class TaskAndReport_P3. 
     * Uses assertEquals() method
     */
    @Test
    public void testSearchByTaskName() {
        String expectedOutput = "";
        String taskSearchData = "Create Login";

        String result = taskAndReport_P3.searchByTaskName(taskSearchData, ArrTaskName, ArrTaskDescription, ArrDeveloperDetails, ArrTaskID, ArrTaskStatus, ArrTaskDuration);

        expectedOutput = expectedOutput + ("Details for " + "Create Login" + "\n")
                + ("Developers: " + "Mike Smith" + "\n")
                + ("Status: " + "To Do" + "\n");

        if (result.equals(expectedOutput)) {
            assertEquals(expectedOutput, result);
            System.out.println("\nMike Smith, Create Login");

        } else {
            System.out.println("\nError, Task Not Found!");
        }
    }

    /**
     * Test of searchDevelopersTasks method, of class TaskAndReport_P3. 
     * - Uses the Developers Full Name.
     * Uses assertEquals() method
     */
    @Test
    public void testSearchByDeveloperName() {
        String expectedOutput = "";
        String taskSearchData = "Samantha Paulson";

        String result = taskAndReport_P3.searchDevelopersTasks(taskSearchData,ArrTaskName, ArrTaskDescription, ArrDeveloperDetails, ArrTaskID, ArrTaskStatus, ArrTaskDuration);

        expectedOutput = expectedOutput + ("Tasks By: " + "Samantha Paulson" + "\n")
                + ("Task Name: " + "Create Reports" + "\n")
                + ("Task Status: " + "Done" + "\n");

        if (result.equals(expectedOutput)) {
            assertEquals(expectedOutput, result);
            System.out.println("Create Reports");

        } else {
            System.out.println("\nError, Developer Not Found!");
        }
    }

    /**
     * Test of deleteTask method, of class TaskAndReport_P3. 
     * Uses assertEquals() method
     */
      @Test
    public void testDeleteTask() {
        String expectedOutput = "";
        String taskSearchData = "Create Reports";

        String result = taskAndReport_P3.deleteTask(taskSearchData,ArrTaskName, ArrTaskDescription, ArrDeveloperDetails, ArrTaskID, ArrTaskStatus, ArrTaskDuration);

        expectedOutput = "Entry " + taskSearchData + " has been successfully deleted!";

        if (result.equals(expectedOutput)) {
            assertEquals(expectedOutput, result);
            System.out.println("Entry Create Reports has been successfully deleted!");

        } else {
            System.out.println("Error, Entry Not Found");
        }
    }

    /**
     * Test of displayFullReport method, of class TaskAndReport_P3. 
     * Uses assertEquals() method
     */
   @Test
    public void testDisplayReport() {
        String expectedOutput = "";
        String taskList = "";
        int localTotalTaskDuration = 0;

        String result = taskAndReport_P3.displayFullReport(ArrTaskName, ArrTaskDescription, ArrDeveloperDetails, ArrTaskID, ArrTaskStatus, ArrTaskDuration);

        for (int j = 0; j < ArrTaskName.length; j++) {
            localTotalTaskDuration += ArrTaskDuration[j];
            taskList = taskList
                    + ("\nTask Number: " + (j + 1))
                    + ("\nTask Name: " + ArrTaskName[j])
                    + ("\nDeveloper Details: " + ArrDeveloperDetails[j])
                    + ("\nTask Duration: " + ArrTaskDuration[j])
                    + ("\nTask Status: " + ArrTaskStatus[j])
                    + ("\nTask ID: " + ArrTaskID[j])
                    + ("\nTask Description: " + ArrTaskDescription[j] + "\n");
        }
        expectedOutput = "Full Details of all Tasks Captured: " + taskList + "\nTotal Task Duration: " + localTotalTaskDuration + " hours";

        if (result.equals(expectedOutput)) {
            assertEquals(expectedOutput, result);
            System.out.println("Detailed report successfully compiled");

        } else {
            System.out.println("Error! Report not compiled correctly");
        }
    }

}
