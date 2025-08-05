import java.util.*;
import java.time.LocalDate;

public class TaskManagerApp {
    private static final String FILENAME = "tasks.dat";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TaskManager manager = new TaskManager();

        // Try to load tasks from file
        try {
            manager.loadTasks(FILENAME);
            System.out.println("Tasks loaded successfully.");
        } catch (Exception e) {
            System.out.println("No saved tasks found.");
        }

        while (true) {
            System.out.println("\n--- Task Manager ---");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Mark Task As Complete");
            System.out.println("4. Delete Task");
            System.out.println("5. Save and Exit");
            System.out.print("Select an option: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input.");
                continue;
            }

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Title: ");
                        String title = scanner.nextLine();
                        System.out.print("Description: ");
                        String desc = scanner.nextLine();
                        System.out.print("Due Date (YYYY-MM-DD): ");
                        LocalDate dueDate = LocalDate.parse(scanner.nextLine());
                        manager.addTask(new Task(title, desc, dueDate));
                        System.out.println("Task added!");
                        break;
                    case 2:
                        int idx = 1;
                        for (Task t : manager.getTasks()) {
                            System.out.println(idx++ + ". " + t);
                        }
                        break;
                    case 3:
                        System.out.print("Enter task number to mark complete: ");
                        int comp = Integer.parseInt(scanner.nextLine()) - 1;
                        manager.markTaskCompleted(comp);
                        System.out.println("Task marked as complete.");
                        break;
                    case 4:
                        System.out.print("Enter task number to delete: ");
                        int del = Integer.parseInt(scanner.nextLine()) - 1;
                        manager.deleteTask(del);
                        System.out.println("Task deleted.");
                        break;
                    case 5:
                        manager.saveTasks(FILENAME);
                        System.out.println("Tasks saved. Exiting.");
                        return;
                    default:
                        System.out.println("Invalid option.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
