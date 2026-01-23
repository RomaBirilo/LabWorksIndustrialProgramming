import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;

enum Priority {
    LOW,
    MEDIUM,
    HIGH
}


public class Task implements Comparable<Task> {
    private int id;
    private String title;
    private String description;
    private Priority priority;
    private LocalDate deadline;


    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;

    public Task(int id, String title, String description, Priority priority, LocalDate deadline) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.deadline = deadline;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public Priority getPriority() { return priority; }
    public LocalDate getDeadline() { return deadline; }

    @Override
    public String toString() {
        return String.format("ID: %d | Приоритет: %s | Срок: %s | %s: %s",
                id, priority, deadline.format(FORMATTER), title, description);
    }


    public String toCsvString() {
        return String.format("%d,%s,%s,%s,%s",
                id, title, description, priority, deadline.format(FORMATTER));
    }


    public static Task fromCsvString(String csvLine) {
        String[] parts = csvLine.split(",");
        if (parts.length != 5) {
            throw new IllegalArgumentException("Неверный формат строки CSV: " + csvLine);
        }
        int id = Integer.parseInt(parts[0]);
        Priority priority = Priority.valueOf(parts[3]);
        LocalDate deadline = LocalDate.parse(parts[4], FORMATTER);
        return new Task(id, parts[1], parts[2], priority, deadline);
    }


    public static Comparator<Task> priorityDeadlineComparator = Comparator
            .comparing(Task::getPriority)
            .reversed()
            .thenComparing(Task::getDeadline);

    @Override
    public int compareTo(Task other) {
        return priorityDeadlineComparator.compare(this, other);
    }
}
