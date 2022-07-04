/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package st10048211_poe_task;

import javax.swing.JOptionPane;

/**
 *
 * @author anjali - ST10048211
 */
// -------------------------------------POE TASK 3------------------------------------------------------------
public class TaskAndReport_P3 {

    // Declared a global variable to count the Total duration of tasks, in hours
    static int TotalDuration = 0;

    // Declared empty global arrays
    static String[] ArrTaskName;
    static String[] ArrTaskDescription;
    static String[] ArrDeveloperDetails;
    static String[] ArrTaskID;
    static String[] ArrTaskStatus;
    static int[] ArrTaskDuration;

    //// Data used for testing option 2 ShowReportMenu()
//    static String[] ArrTaskName = {"Create Login", "Create Add Features", "Create Reports", "Add Arrays"};
//    static String[] ArrTaskDescription = {"Create the login feature", "Enable the add features", "Time to create reports", "Change task 2 to add arrays"};
//    static String[] ArrDeveloperDetails = {"Mike Smith", "Edward Harrison", "Samantha Paulson", "Glenda Oberholzer"};
//    static String[] ArrTaskID = {"CR:1:IKE", "CR:2:ARD", "CR:3:THA", "AD:4:NDA"};
//    static String[] ArrTaskStatus = {"To Do", "Done", "Done", "To Do"};
//    static int[] ArrTaskDuration = {5, 8, 11, 11};
    /* 
        This method checkTaskDescription(),with 1 parameter, ensures that the description entered, is no more than 50 characters in length.
        Same as Task 2
     */
    public static boolean checkTaskDescription(String pTaskDescription) {
        if (pTaskDescription.length() < 50) {
            return true;
        } else {
            return false;
        }
    }

    /* 
        This method createTaskID(),with 3 parameter, Autogenrates a Task ID which has:
            - The first 2 letters of the Task Name, 
            - Followed by a colon (:),
            - Then Task Number, which is the value from the loop in the TaskDetails(),
            - Followed by a colon (:),
            - And Lastly the last 3 letters of the Developers first name.
          This method will return the String value in uppercase
        Same as Task 2
     */
    public static String createTaskID(String pTaskName, int pTaskNumber, String pDevDetails) {
        String taskID;
        int spaceIndex = pDevDetails.indexOf(' ');
        taskID = pTaskName.substring(0, 2) + ":" + (pTaskNumber) + ":" + pDevDetails.substring(spaceIndex - 3, spaceIndex);

        return taskID.toUpperCase();
    }

    /* 
        This method printTaskDetails(),with 7 parameter, will return a String with the details of the each task
        Same as Task 2
     */
    public static String printTaskDetails(String pTaskStatus, String pDeveloperDetails, int pTaskCounter, String pTaskName, String pTaskDescription, String pTaskID, int pTaskDuration) {
        // correctly format the developers firstname and lastname. to capitalize the first letter of each name
        int spaceIndex = pDeveloperDetails.indexOf(' ');
        String firstName = pDeveloperDetails.substring(0, 1).toUpperCase() + pDeveloperDetails.substring(1, spaceIndex);
        String lastName = pDeveloperDetails.substring(spaceIndex + 1, spaceIndex + 2).toUpperCase() + pDeveloperDetails.substring(spaceIndex + 2, pDeveloperDetails.length());
        String fullDevName = firstName + " " + lastName;

        String strPrintedTaskDetails = "Task Status: " + pTaskStatus
                + "\nDeveloper Details: " + fullDevName
                + "\nTask Number: " + pTaskCounter
                + "\nTask Name: " + pTaskName
                + "\nTask Description: " + pTaskDescription
                + "\nTask ID: " + pTaskID
                + "\nDuration: " + pTaskDuration + " hours";

        return strPrintedTaskDetails;
    }

    /* 
        This method returnTotalHours(), with 1 parameter, will return the accumalated value of the Duration of all the tasks.
        Same as Task 2
     */
    public static int returnTotalHours(int duration) {
        TotalDuration = TotalDuration + duration;
        return TotalDuration;
    }

    /* 
        This method TaskDetails():
        Firstly, asks the user the number of tasks he/she wishes to enter.
        Next, all the variables for the required input is declared and initialized.
        With the help of a loop, we get the user input for the tasks depending on the number of tasks the user wishes to enter.
            In the loop the user, the following info is received and stored in the global arrays declared:
                - Task Name
                - Task Description - Less than 50 words - if its longer user will be asked to re-enter the description
                - Developer Details (First Name and Last Name)
                - Task Duration (In hours) it will take for the taks to be completed
                - Task ID - Which is autogenerated in the createTaskID() method
                - Task Status, through showOptionDialog in JOptionPane
        From Task 2 Task Class                    
     */
    public static void TaskDetails() {
        int nrOfTasks = Integer.parseInt(JOptionPane.showInputDialog(null, "How many tasks would you like to add? ", "Number of Tasks", JOptionPane.QUESTION_MESSAGE));

        // Options for the showOptionDialog in JOptionPane - 3 items in an array called Object
        Object[] taskStatusOptions = {"To Do", "Done", "Doing"};

        int totalTaskDuration = 0;
        TotalDuration = 0;

        // declaring new temporary arrays with the nrOfTasks as the size of the array
        String[] taskNameArr = new String[nrOfTasks];
        String[] taskDescriptionArr = new String[nrOfTasks];
        String[] developerDetailsArr = new String[nrOfTasks];
        String[] taskIDArr = new String[nrOfTasks];
        String[] taskStatusArr = new String[nrOfTasks];
        int[] taskDurationArr = new int[nrOfTasks];

        // For loop to get through all the tasks
        for (int i = 0; i < nrOfTasks; i++) {
            // Task Name
            taskNameArr[i] = JOptionPane.showInputDialog(null, "Task " + (i + 1) + ": Enter Task Name: ");

            // Task Description - Uses the checkTaskDescription() method.
            do {
                taskDescriptionArr[i] = JOptionPane.showInputDialog(null, "Task " + (i + 1) + ": Enter a Task Description in no more than 50 characters");
                if (checkTaskDescription(taskDescriptionArr[i]) == false) {
                    JOptionPane.showMessageDialog(null, "Please enter a Task Description in no more than 50 words!", "ERROR", JOptionPane.ERROR_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(null, "Task successfully captured!", "SUCCESS", JOptionPane.INFORMATION_MESSAGE);
                }
            } while (checkTaskDescription(taskDescriptionArr[i]) == false);

            // Developer Details (First Name and Last Name)
            // ***Assume the user enters First Name and Last Name, each of more than 3 characters 
            developerDetailsArr[i] = JOptionPane.showInputDialog(null, "Task " + (i + 1) + ": Enter the First name and Last name of Developer assigned to Task:");

            // Task Duration (In hours) 
            taskDurationArr[i] = Integer.parseInt(JOptionPane.showInputDialog(null, "Task " + (i + 1) + ": Enter the Task Duration (in Hours): "));

            // Task ID - Autogenerated in the createTaskID() method
            taskIDArr[i] = createTaskID(taskNameArr[i], ((i + 1)), developerDetailsArr[i]);

            /*
                // Task Status, through showOptionDialog in JOptionPane with 3 options(button) ("To Do",  "Done" "Doing")
                // CODE ATTRIBUTION:
                // showConfirmDialog with different array types
                //https://mkyong.com/swing/java-swing-joptionpane-showoptiondialog-example/
                // Author Name: Marilena 
                // Author Link:https://mkyong.com/author/marilena/ 
             */
            int taskStatus = JOptionPane.showOptionDialog(null, "Task " + (i + 1) + ": Select the Task Status", "Click a button",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, taskStatusOptions, taskStatusOptions[0]);
            switch (taskStatus) {
                case 0:
                    taskStatusArr[i] = "To Do";
                    break;
                case 1:
                    taskStatusArr[i] = "Done";
                    break;
                default:
                    taskStatusArr[i] = "Doing";
                    break;
            }

            // The task duration Hours are passed into the retrunTotalHours() method and the result is stored in variable 'totalTaskDuration'
            totalTaskDuration = returnTotalHours(taskDurationArr[i]);

            // In a JOptionPane, the printTaskDetails() method is called to display the individual task details
            JOptionPane.showMessageDialog(null, printTaskDetails(taskStatusArr[i], developerDetailsArr[i], (i + 1), taskNameArr[i], taskDescriptionArr[i], taskIDArr[i], taskDurationArr[i]),
                    ("Task " + (i + 1) + " Details"), JOptionPane.INFORMATION_MESSAGE);

        }

        // message dialog to show the total Task duration hours // From Task 2
        JOptionPane.showMessageDialog(null, "Total Task Duration: " + totalTaskDuration + " hours", "Total Duration", JOptionPane.INFORMATION_MESSAGE);

        //The temp arrays now fill the global arrays with values. Set them equal to each other.
        ArrTaskName = taskNameArr;
        ArrDeveloperDetails = developerDetailsArr;
        ArrTaskDuration = taskDurationArr;
        ArrTaskStatus = taskStatusArr;
        ArrTaskID = taskIDArr;
        ArrTaskDescription = taskDescriptionArr;

//        Full list will be displayed in option 3 of Option 2 - Show Report in the main menu.
//        ListPrintOut(); 
    } //end of method

//    public static void ListPrintOut() {
//        String reportString = "";
//        for (int j = 0; j < ArrTaskName.length; j++) {
//            reportString = reportString
//                    + ("\nTask Number: " + (j + 1))
//                    + ("\nTask Name: " + ArrTaskName[j])
//                    + ("\nDeveloper Details: " + ArrDeveloperDetails[j])
//                    + ("\nTask Duration: " + ArrTaskDuration[j])
//                    + ("\nTask Status: " + ArrTaskStatus[j])
//                    + ("\nTask ID: " + ArrTaskID[j])
//                    + ("\nTask Description: " + ArrTaskDescription[j] + "\n");
//        }
//        JOptionPane.showMessageDialog(null, "Full Details of all Tasks Captured: " + reportString);
//    }
    /* 
        This method Option2Prompt(), shows the option menu for option 2 and captures the user input which is a String, converts it to int and returns it to use in ShowReportMenu()
     */
    public static int Option2Prompt() {
        String strOption2Selection = JOptionPane.showInputDialog(null, "Select an option from the menu below: \n"
                + "Type: \n"
                + "--------\n"
                + "1. To Display all tasks with status 'Done'\n"
                + "2. To Display task and developer with longest duration\n"
                + "3. To Display a full report of all the tasks captured\n\n"
                + "--------\n"
                + "4. To Search for a task by Task Name\n"
                + "5. To Search for all tasks assigned to a specific developer\n\n"
                + "--------\n"
                + "6. To Delete a task\n\n"
                + "To go back to main menu, type '99'");
        int option2Selection = Integer.parseInt(strOption2Selection);
        return option2Selection;
    }

    // In order for the menu to continue until the user wants to quit (select option 99), I used a while loop
    // If Option 1 is selected then displayTasksDone() method is called
    // Once its done the Option menu is displayed, for another option 
    // If Option 2 is selected then displayLongestTask() method is Called 
    // the Option menu is displayed once again, for the next option 
    // If Option 3 is selected then displayFullReport() method is Called 
    // the Option menu is displayed once again, for the next option 
    // If Option 4 is selected then a prompt is displayed to enter the task name to search for the task. Then searchByTaskName() method is Called 
    // the Option menu is displayed once again, for the next option 
    // If Option 5 is selected then a prompt is displayed to enter the developers first name and last name to search for the task. Then searchDevelopersTasks() method is Called 
    // the Option menu is displayed once again, for the next option 
    // If Option 6 is selected then a prompt is displayed to enter the task name to search for the task. Then deleteTask() method is Called to remove the specific task if found 
    // the Option menu is displayed once again, for the next option 
    // If the user did not select between 1-6 or 99 to exit, a error message is diplayed saying invalid 
    // the Option menu is displayed once again, to put a correct option
    // Once the user selects 99 the program will return back to the main menu
    public static void ShowReportMenu() {
        int option2Selection = Option2Prompt();

        while (option2Selection != 99) {
            if (option2Selection == 1) {
                displayTasksDone();
                option2Selection = Option2Prompt();
            } else if (option2Selection == 2) {
                JOptionPane.showMessageDialog(null, displayLongestTask(ArrTaskDuration, ArrTaskName, ArrDeveloperDetails), "Longest Duration Task", JOptionPane.INFORMATION_MESSAGE);
                option2Selection = Option2Prompt();
            } else if (option2Selection == 3) {
                JOptionPane.showMessageDialog(null, displayFullReport(ArrTaskName, ArrDeveloperDetails, ArrDeveloperDetails, ArrTaskID, ArrTaskStatus, ArrTaskDuration), "Task Report", JOptionPane.INFORMATION_MESSAGE);
                option2Selection = Option2Prompt();
            } else if (option2Selection == 4) {
                String task = JOptionPane.showInputDialog(null, "Enter Task Name: ");
                JOptionPane.showMessageDialog(null, searchByTaskName(task, ArrTaskName, ArrTaskDescription, ArrDeveloperDetails, ArrTaskID, ArrTaskStatus, ArrTaskDuration),
                        "Search Result Task", JOptionPane.INFORMATION_MESSAGE);
                option2Selection = Option2Prompt();
            } else if (option2Selection == 5) {
                String developerDetails = JOptionPane.showInputDialog(null, "Enter the developers first name and last name: ");
                JOptionPane.showMessageDialog(null, searchDevelopersTasks(developerDetails, ArrTaskName, ArrTaskDescription, ArrDeveloperDetails, ArrTaskID, ArrTaskStatus, ArrTaskDuration),
                        "Search Result Developer", JOptionPane.INFORMATION_MESSAGE);
                option2Selection = Option2Prompt();
            } else if (option2Selection == 6) {
                String taskToRemove = JOptionPane.showInputDialog(null, "Enter Name of Task, to delete");
                JOptionPane.showMessageDialog(null, deleteTask(taskToRemove, ArrTaskName, ArrTaskDescription, ArrDeveloperDetails, ArrTaskID, ArrTaskStatus, ArrTaskDuration),
                        "Delete", JOptionPane.INFORMATION_MESSAGE);
                option2Selection = Option2Prompt();
            } else if ((option2Selection != 1) || (option2Selection != 2) || (option2Selection != 3)
                    || (option2Selection != 4) || (option2Selection != 5) || (option2Selection != 6)
                    || (option2Selection != 99)) {
                JOptionPane.showMessageDialog(null, "Please select a valid option!", "ERROR", JOptionPane.ERROR_MESSAGE);
                option2Selection = Option2Prompt();
            }
        }
    }

    /*    
        This method displayTasksDone will display the Developer Details, Task Name, and Task Duration of all the tasks with the status of "Done"
     */
    public static void displayTasksDone() {
        // Declared and initialized variables to use in the method  
        int foundIndex = 0;
        boolean found = false;
        String outputString = "";
        outputString = outputString + ("Tasks Completed (Status: done): \n");

        // If the array is empty or the index is not in array range show and message box stating there is no available tasks
        if (ArrTaskStatus == null || ArrTaskStatus.length == 0) {
            JOptionPane.showMessageDialog(null, "Please Add Tasks!!", "No Tasks Available!", JOptionPane.ERROR_MESSAGE);
        } else { // else it will search the arrays and display the relevant information if found
            for (int i = 0; i < ArrTaskStatus.length; ++i) {
                if (ArrTaskStatus[i].equals("Done")) {
                    found = true;
                    foundIndex = i;
                    if (found) {
                        for (int j = 0; j < ArrTaskStatus.length; j++) {
                            if (j == foundIndex) {
                                outputString = outputString + ("Task Name: " + ArrTaskName[j] + "\n")
                                        + ("Developers: " + ArrDeveloperDetails[j] + "\n")
                                        + ("Task Duration: " + ArrTaskDuration[j] + "\n\n");
                            }
                        }
                    }
                }
            }
            JOptionPane.showMessageDialog(null, outputString, "Completed Task", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    /*
        This method displayLongestTask will display the Developer Details Task Name and Task Duration of the task with the longest duration
        It has 3 array parameters
     */
    public static String displayLongestTask(int[] pArrTaskDuration, String[] pArrTaskName, String[] pArrDeveloperDetails) {
        // Declared and initialized variables to use in the method  
        String outputString = "";

        // If the array is empty or the index is not in array range show and message box stating there is no available tasks
        if (pArrTaskDuration == null || pArrTaskDuration.length == 0) {
            outputString = "No Tasks Available! Please Add Tasks!!";
        } else { // else it will search the arrays and display the relevant information if found
            int maxDuration = pArrTaskDuration[0];

            for (int j : pArrTaskDuration) { // for each loop
                if (j > maxDuration) {
                    maxDuration = j;
                }
            }

            for (int i = 0; i < pArrTaskDuration.length; i++) {
                if (maxDuration == pArrTaskDuration[i]) {
                    outputString = outputString + ("Task with Longest Duration is " + pArrTaskName[i] + "\n")
                            + ("Developer Name: " + pArrDeveloperDetails[i] + "\n")
                            + ("Duration in hours: " + maxDuration + "\n");
                }
            }
        }
        return outputString;
    }

    /*
        This method displayFullReport will display a report that lists the full details of all the tasks captured - Display everything in all the arrays
        It has 6 array parameters
     */
    public static String displayFullReport(String[] pArrTaskName, String[] pArrTaskDescription, String[] pArrDeveloperDetails, String[] pArrTaskID, String[] pArrTaskStatus, int[] pArrTaskDuration) {
        // Declared and initialized variables to use in the method  
        String reportString = "";
        String taskList = "";
        int localTotalTaskDuration = 0;

        // If the array is empty or the index is not in array range show and message box stating there is no available tasks
        if (pArrTaskName == null || pArrTaskName.length == 0) {
            reportString = "No Tasks Available! Please Add Tasks!!";
        } else { // else it will search the arrays and display the relevant information if found
            for (int j = 0; j < pArrTaskName.length; j++) {
                localTotalTaskDuration += pArrTaskDuration[j];
                taskList = taskList
                        + ("\nTask Number: " + (j + 1))
                        + ("\nTask Name: " + pArrTaskName[j])
                        + ("\nDeveloper Details: " + pArrDeveloperDetails[j])
                        + ("\nTask Duration: " + pArrTaskDuration[j])
                        + ("\nTask Status: " + pArrTaskStatus[j])
                        + ("\nTask ID: " + pArrTaskID[j])
                        + ("\nTask Description: " + pArrTaskDescription[j] + "\n");
            }
            reportString = "Full Details of all Tasks Captured: " + taskList + "\nTotal Task Duration: " + localTotalTaskDuration + " hours";
        }
        return reportString;
    }

    /*    
        This method searchByTaskName will Search for a task with Task Name, display the Task Name, Developer Details and Task Status
        It has 1 parameter, which is used to capture the task name the user enters in the ShowReportMenu() method, that the users wants to search by
     */
    public static String searchByTaskName(String pTaskName, String[] pArrTaskName, String[] pArrTaskDescription, String[] pArrDeveloperDetails, String[] pArrTaskID, String[] pArrTaskStatus, int[] pArrTaskDuration) {
        // Declared and initialized variables to use in the method 
        String outputString = "";
        String NotFound = "Task Not Found!";
        // If the array is empty or the index is not in array range show and message box stating there is no available tasks
        if (pArrTaskName == null || pArrTaskName.length == 0) {
            outputString = "No Tasks! Array is empty!!";
        } else { // else it will search the arrays and display the relevant information if found
            int foundIndex = 0;
            boolean found = false;
            String stringFound = "";

            for (int i = 0; i < pArrTaskName.length; ++i) {
                if (pTaskName.equalsIgnoreCase(pArrTaskName[i])) {
                    found = true;
                    foundIndex = i;
                    for (int j = 0; j < pArrTaskName.length; j++) {

                        // if the index is
                        if (j == foundIndex) {
                            stringFound = stringFound + ("Details for " + pArrTaskName[j] + "\n")
                                    + ("Developers: " + pArrDeveloperDetails[j] + "\n")
                                    + ("Status: " + pArrTaskStatus[j] + "\n");
                        }
                    }
                    outputString = stringFound;
                } else if (!found) {
                    outputString = NotFound;
                }
            }
        }
        return outputString;
    }

    /*    
       This method searchDevelopersTasks will search for all the tasks assigned to a developer and display the Developer Details, Task Name and Task Status
       It has 1 parameter, which is used to capture the developers details the user enters in the ShowReportMenu() method, that the users wants to search by
     */
    public static String searchDevelopersTasks(String pDevDetails, String[] pArrTaskName, String[] pArrTaskDescription, String[] pArrDeveloperDetails, String[] pArrTaskID, String[] pArrTaskStatus, int[] pArrTaskDuration) {
        // Declared and initialized variables to use in the method  
        String outputString = "";
        String NotFound = "Developer Not Found!";
        // If the array is empty or the index is not in array range show and message box stating there is no available tasks
        if (pArrDeveloperDetails == null || pArrDeveloperDetails.length == 0) {
//            JOptionPane.showMessageDialog(null, "No Tasks! Array is empty!!");
            outputString = "No Tasks! Array is empty!!";
        } else { // else it will search the arrays and display the relevant information if found
            int foundIndex = 0;
            boolean found = false;
            String devTaskDetails = "";

            for (int i = 0; i < pArrDeveloperDetails.length; ++i) {
                if (pDevDetails.equalsIgnoreCase(pArrDeveloperDetails[i])) {
                    found = true;
                    foundIndex = i;
                    for (int j = 0; j < pArrDeveloperDetails.length; j++) {
                        // if the index is
                        if (j == foundIndex) {
                            devTaskDetails = devTaskDetails + ("Tasks By: " + pArrDeveloperDetails[j] + "\n")
                                    + ("Task Name: " + pArrTaskName[j] + "\n")
                                    + ("Task Status: " + pArrTaskStatus[j] + "\n");
                        }
                    }
                    outputString = devTaskDetails;
                } else if (!found) {
                    outputString = NotFound;
                }
            }
        }
        return outputString;
    }

    /*
        This method deleteTask will Delete a task using the task name which is prompted in the ShowReportMenu()
        It has 1 parameter, which is used to capture the task name the user enters in the ShowReportMenu() method, that the user wanted to delete
     */
    public static String deleteTask(String taskNameToDelete, String[] pArrTaskName, String[] pArrTaskDescription, String[] pArrDeveloperDetails, String[] pArrTaskID, String[] pArrTaskStatus, int[] pArrTaskDuration) {
        // Declared and initialized variables to use in the method 
        String outputString = "";
        // If the array is empty or the index is not in array range show and message box stating there is no available tasks
        if (pArrTaskName == null || pArrTaskName.length == 0) {
            outputString = "No Tasks! Array is empty!!";
        } else { // else it will search the arrays and display the relevant information if found
            boolean found = false;
            int removeIndex = 0;
            String taskName = "";

            for (int j = 0; j < pArrTaskName.length; ++j) {
                if (taskNameToDelete.equalsIgnoreCase(pArrTaskName[j])) {
                    found = true;
                    removeIndex = j;
                    taskName = pArrTaskName[j];
                }
            }
            if (found) {
                // Create another array of size one less
                String[] taskNameArr = new String[pArrTaskName.length - 1];
                String[] taskDescriptionArr = new String[pArrTaskDescription.length - 1];
                String[] developerDetailsArr = new String[pArrDeveloperDetails.length - 1];
                String[] taskIDArr = new String[pArrTaskID.length - 1];
                String[] taskStatusArr = new String[pArrTaskStatus.length - 1];
                int[] taskDurationArr = new int[pArrTaskDuration.length - 1];

                // Copy the elements except the index from original array to the other array
                for (int i = 0, j = 0; i < pArrTaskName.length; i++) {

                    // if the index is the removal element index
                    if (i == removeIndex) {
                        continue;
                    }
                    // if the index is not the removal element index

                    taskNameArr[j] = pArrTaskName[i];
                    taskDescriptionArr[j] = pArrTaskDescription[i];
                    developerDetailsArr[j] = pArrDeveloperDetails[i];
                    taskIDArr[j] = pArrTaskID[i];
                    taskStatusArr[j] = pArrTaskStatus[i];
                    taskDurationArr[j] = pArrTaskDuration[i];

                    j++;
                }
                ArrTaskName = taskNameArr;
                ArrTaskDescription = taskDescriptionArr;
                ArrDeveloperDetails = developerDetailsArr;
                ArrTaskID = taskIDArr;
                ArrTaskStatus = taskStatusArr;
                ArrTaskDuration = taskDurationArr;

                outputString = "Entry " + taskName + " has been successfully deleted!";
            } else {
                outputString = "Task not Found";
            }
        }
        return outputString;
    }
}
