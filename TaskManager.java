import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

// Main class
public class TaskManager {

    // Task class to represent a task
    static class Task {
        private int id;
        private String title;
        private String description;
        private boolean completed;

        public Task(int id, String title, String description) {
            this.id = id;
            this.title = title;
            this.description = description;
            this.completed = false;
        }

        // Getters and setters
        public int getId() { return id; }
        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
        public boolean isCompleted() { return completed; }
        public void setCompleted(boolean completed) { this.completed = completed; }

        @Override
        public String toString() {
            String status = completed ? "Completed" : "Pending";
            return "ID: " + id + " | Title: " + title + " | Description: " + description + " | Status: " + status;
        }
    }

    private ArrayList<Task> tasks;
    private int nextId;

    public TaskManager() {
        tasks = new ArrayList<>();
        nextId = 1;
    }

    // Add a new task
    public void addTask(String title, String description) {
        Task newTask = new Task(nextId++, title, description);
        tasks.add(newTask);
        System.out.println("Task added successfully!");
    }

    // View all tasks
    public void viewAllTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        System.out.println("\n--- All Tasks ---");
        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    // View tasks by status
    public void viewTasksByStatus(boolean completed) {
        System.out.println("\n--- " + (completed ? "Completed" : "Pending") + " Tasks ---");
        boolean found = false;

        for (Task task : tasks) {
            if (task.isCompleted() == completed) {
                System.out.println(task);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No " + (completed ? "completed" : "pending") + " tasks found.");
        }
    }

    // Mark task as completed
    public void markTaskAsCompleted(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                task.setCompleted(true);
                System.out.println("Task marked as completed!");
                return;
            }
        }
        System.out.println("Task with ID " + id + " not found.");
    }

    // Delete a task
    public void deleteTask(int id) {
        for (int i = 0; i < tasks.size(); i++) {
            if (tasks.get(i).getId() == id) {
                tasks.remove(i);
                System.out.println("Task deleted successfully!");
                return;
            }
        }
        System.out.println("Task with ID " + id + " not found.");
    }

    // Main method
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        System.out.println("=== Task Management System ===");

        do {
            System.out.println("\nPlease choose an option:");
            System.out.println("1. Add a new task");
            System.out.println("2. View all tasks");
            System.out.println("3. View pending tasks");
            System.out.println("4. View completed tasks");
            System.out.println("5. Mark task as completed");
            System.out.println("6. Delete a task");
            System.out.println("7. Exit");
            System.out.print("Enter your choice (1-7): ");

            try {
                choice = scanner.nextInt();
                scanner.nextLine();  // Consume newline

                switch (choice) {
                    case 1:
                        System.out.print("Enter task title: ");
                        String title = scanner.nextLine();
                        System.out.print("Enter task description: ");
                        String description = scanner.nextLine();
                        manager.addTask(title, description);
                        break;

                    case 2:
                        manager.viewAllTasks();
                        break;

                    case 3:
                        manager.viewTasksByStatus(false);
                        break;

                    case 4:
                        manager.viewTasksByStatus(true);
                        break;

                    case 5:
                        System.out.print("Enter task ID to mark as completed: ");
                        int completeId = scanner.nextInt();
                        manager.markTaskAsCompleted(completeId);
                        break;

                    case 6:
                        System.out.print("Enter task ID to delete: ");
                        int deleteId = scanner.nextInt();
                        manager.deleteTask(deleteId);
                        break;

                    case 7:
                        System.out.println("Exiting Task Management System. Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid choice. Please enter a number between 1-7.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();  // Clear invalid input
                choice = 0;
            }

        } while (choice != 7);

        scanner.close();
    }
}