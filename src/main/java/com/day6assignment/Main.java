package com.day6assignment;

/**
 * Hello world!
 *
 */


import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

import com.day6assignment.dao.BugDAO;
import com.day6assignment.exceptions.EmptyTitleException;
import com.day6assignment.exceptions.InvalidSeverityException;
import com.day6assignment.models.Bug;
import com.day6assignment.models.Task;
import com.day6assignment.services.IssueService;

public class Main {

    public static void logError(Exception e) {

        try (FileWriter fw =
                     new FileWriter("error.log", true)) {

            fw.write(e.getMessage() + "\n");

        } catch (IOException ioException) {

            System.out.println("Error writing log file.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        IssueService service = new IssueService();

        BugDAO dao = new BugDAO();

        int choice;

        do {

            System.out.println("\n===== Bug Tracker Menu =====");

            System.out.println("1. Add Bug");
            System.out.println("2. Add Task");
            System.out.println("3. View All Issues");
            System.out.println("4. Update Bug Status");
            System.out.println("5. Delete Bug");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            try {

                switch (choice) {

                    case 1:

                        System.out.print("Enter Bug ID: ");
                        int bugId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Title: ");
                        String bugTitle = sc.nextLine();

                        System.out.print("Assigned To: ");
                        String assignedTo = sc.nextLine();

                        System.out.print("Severity: ");
                        String severity = sc.nextLine();

                        System.out.print("Status: ");
                        String status = sc.nextLine();

                        Bug bug = new Bug(
                                bugId,
                                bugTitle,
                                assignedTo,
                                severity,
                                status
                        );

                        service.addIssue(bug);

                        dao.insertBug(bug);

                        break;

                    case 2:

                        System.out.print("Enter Task ID: ");
                        int taskId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Title: ");
                        String taskTitle = sc.nextLine();

                        System.out.print("Assigned To: ");
                        String taskAssigned = sc.nextLine();

                        System.out.print("Estimated Hours: ");
                        int hours = sc.nextInt();

                        Task task = new Task(
                                taskId,
                                taskTitle,
                                taskAssigned,
                                hours
                        );

                        service.addIssue(task);

                        break;

                    case 3:

                        service.displayAllIssues();

                        System.out.println("\nDatabase Bugs:");

                        dao.getAllBugs();

                        break;

                    case 4:

                        System.out.print("Enter Bug ID: ");
                        int updateId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Status: ");
                        String newStatus = sc.nextLine();

                        dao.updateStatus(updateId, newStatus);

                        break;

                    case 5:

                        System.out.print("Enter Bug ID: ");

                        int deleteId = sc.nextInt();

                        dao.deleteBug(deleteId);

                        break;

                    case 6:

                        System.out.println("Exiting Application...");
                        break;

                    default:

                        System.out.println("Invalid Choice");
                }

            } catch (EmptyTitleException |
                     InvalidSeverityException e) {

                System.out.println("Custom Exception: "
                        + e.getMessage());

                logError(e);

            } catch (Exception e) {

                System.out.println("General Exception: "
                        + e.getMessage());

                logError(e);
            }

        } while (choice != 6);

        sc.close();
    }
}