import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class Manager {
    private List<Task> tasks = new ArrayList<>();
    private final String fileName = "tasks.txt";
    private int nextId = 1;

    public Manager() {
        loadTasks();
    }


    public void displayTasks() {

        List<Task> sortedTasks = new ArrayList<>(tasks);
        sortedTasks.sort(Task.priorityDeadlineComparator);

        if (sortedTasks.isEmpty()) {
            System.out.println("Список задач пуст.");
            return;
        }

        System.out.println("--- Список Задач (Отсортированный) ---");
        for (Task task : sortedTasks) {
            System.out.println(task);
        }
        System.out.println("--------------------------------------");
    }


    public void addTask(String title, String description, Priority priority, LocalDate deadline) {
        Task newTask = new Task(nextId++, title, description, priority, deadline);
        tasks.add(newTask);
        System.out.println("Задача добавлена: ID " + newTask.getId());
    }


    public void removeExpiredTasks() {
        LocalDate today = LocalDate.now();
        boolean removed = tasks.removeIf(task -> task.getDeadline().isBefore(today));
        if (removed) {
            System.out.println("Устаревшие задачи удалены.");
        } else {
            System.out.println("Устаревших задач не найдено.");
        }
    }


    private void loadTasks() {
        File file = new File(fileName);
        if (!file.exists()) {
            System.out.println("Файл задач не найден, будет создан новый.");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                try {
                    Task task = Task.fromCsvString(line);
                    tasks.add(task);
                    if (task.getId() >= nextId) {
                        nextId = task.getId() + 1;
                    }
                } catch (Exception e) {
                    System.err.println("Ошибка при чтении строки из файла: " + line);
                }
            }
            System.out.println("Загружено " + tasks.size() + " задач.");
        } catch (IOException e) {
            System.err.println("Ошибка чтения файла задач: " + e.getMessage());
        }
    }


    public void saveTasks() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
            for (Task task : tasks) {
                pw.println(task.toCsvString());
            }
            System.out.println("Задачи сохранены в " + fileName);
        } catch (IOException e) {
            System.err.println("Ошибка записи файла задач: " + e.getMessage());
        }
    }
}
