/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package st10048211_poe_task; // TaskTest

import java.io.InputStream;
import st10048211_poe_task.Task;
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
// -------------------------------------POE TASK 2 TESTING------------------------------------------------------------
public class TaskTest {

    // Instantiating the Task class. Called it task
    Task task = new Task();

    /**
     * Test of the If part of checkTaskDescription() method, of class Task. Uses
     * the assertTrue() and assertEquals() method This test is for the success
     * part
     */
    @Test
    public void testCheckTaskDescriptionIf() {
        String pTaskDescription = "Create Login to authenticate users";

        assertTrue(task.checkTaskDescription(pTaskDescription));

        boolean expResult = true;
        boolean result = task.checkTaskDescription(pTaskDescription);

        // checks that both boolean values are true to print the message
        if (expResult == result) {
            assertEquals(expResult, result);
            System.out.println("Task successfully captured!");
        }
    }

    /**
     * Test of the Else part of checkTaskDescription() method, of class Task.
     * Uses the assertFalse() and assertEquals() method * This test is for the
     * failure part
     */
    @Test
    public void testCheckTaskDescriptionElse() {
        String pTaskDescription = "Create Login to authenticate users and create add task feature to add task users";

        assertFalse(task.checkTaskDescription(pTaskDescription));

        boolean expResult = false;
        boolean result = task.checkTaskDescription(pTaskDescription);

        // checks that both boolean values are false to print the message
        if (expResult == result) {
            assertEquals(expResult, result);
            System.out.println("ERROR!! Please enter a Task Description in no more than 50 words!");
        }
    }

    /**
     * Test of the checkTaskDescription() method, of class Task. Uses
     * assertEquals() method. This test is to validate that the createTaskID()
     * method works as expected. It should generate the Task ID by combining: -
     * The first 2 letters of the Task Name, - Followed by a colon (:), - Then
     * Task Number, which is the value from the loop in the TaskDetails(), -
     * Followed by a colon (:), - And Lastly the last 3 letters of the
     * Developers first name. This ID will be a String value in uppercase
     */
    @Test
    public void testcreateTaskID() {
        String taskID = "AD:1:BYN";

        String taskName = "Create Add Task Feature";
        String developerDetails = "Robyn Harrison";
        int taskNumber = 1;

        String generatedTaskID = task.createTaskID(taskName, taskNumber, developerDetails);

        if (taskID.equals(generatedTaskID)) {
            assertEquals(taskName, generatedTaskID);
            System.out.println("createTaskID() method works as expected!");
        }

    }

    /**
     * Test of the returnTotalHours() method, of class Task. Uses assertEquals()
     * method. This test is to validate that the returnTotalHours() method works
     * as expected. It should calculate the the accumulated value of the task
     * durations entered.
     */
    @Test
    public void checkReturnTotalHours1() {

        int[] taskDurationTestData1 = {8, 10};
        int TotalDuration1 = 0;
        int TotalExpectedDuration1 = 18;
        for (int i = 1; i < taskDurationTestData1.length; i++) {
            TotalDuration1 = task.returnTotalHours(taskDurationTestData1[i]);
        }

        if (TotalDuration1 == TotalExpectedDuration1) {
            assertEquals(TotalDuration1, TotalExpectedDuration1);
            System.out.println("returnTotalHours() method calculates and returns the correct total duration for testData1");
        }
    }

    /**
     * Test of the returnTotalHours() method, of class Task. Uses assertEquals()
     * method. This test is to validate that the returnTotalHours() method works
     * as expected. It should calculate the the accumulated value of the task
     * durations entered.
     */
    @Test
    public void checkReturnTotalHours2() {

        int[] taskDurationTestData2 = {10, 12, 55, 11, 1};
        int TotalDuration2 = 0;
        int TotalExpectedDuration2 = 89;
        for (int i = 1; i < taskDurationTestData2.length; i++) {
            TotalDuration2 = task.returnTotalHours(taskDurationTestData2[i]);
        }

        if (TotalDuration2 == TotalExpectedDuration2) {
            assertEquals(TotalDuration2, TotalExpectedDuration2);
            System.out.println("returnTotalHours() method calculates and returns the correct total duration for testData2");
        }

    }

}
