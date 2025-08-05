import java.util.*;
import java.io.*;
import java.time.LocalDate;

public class TaskManager {
    private List<Task> tasks;

    public TaskManager() {
        this.tasks = new ArrayList<>();
    }

    public void addTask(Task task) {
        tasks.add(task);
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public void deleteTask(int index) {
        tasks.remove(index);
    }

    public void markTaskCompleted(int index) {
        tasks.get(index).setCompleted(true);
    }

    public void saveTasks(String filename) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(tasks);
        }
    }

    @SuppressWarnings("unchecked")
    public void loadTasks(String filename) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            tasks = (List<Task>) ois.readObject();
        }
    }
}
