import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Manager manager = new Manager();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\nВыберите операцию:");
            System.out.println("1. Вывести все задачи");
            System.out.println("2. Добавить новую задачу");
            System.out.println("3. Удалить истекшие задачи");
            System.out.println("4. Выйти и сохранить");
            System.out.print("Ваш выбор: ");

            if (scanner.hasNextInt()) {
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        manager.displayTasks();
                        break;
                    case 2:
                        System.out.print("Введите название: ");
                        String title = scanner.nextLine();
                        System.out.print("Введите описание: ");
                        String description = scanner.nextLine();
                        System.out.print("Введите приоритет (LOW, MEDIUM, HIGH): ");
                        Priority priority = null;
                        try {
                            priority = Priority.valueOf(scanner.nextLine().toUpperCase());
                        } catch (IllegalArgumentException e) {
                            System.out.println("Неверный приоритет. Используется MEDIUM.");
                            priority = Priority.MEDIUM;
                        }
                        System.out.print("Введите срок (YYYY-MM-DD): ");
                        LocalDate deadline = null;
                        try {
                            deadline = LocalDate.parse(scanner.nextLine());
                        } catch (DateTimeParseException e) {
                            System.out.println("Неверный формат даты. Используется завтрашний день.");
                            deadline = LocalDate.now().plusDays(1);
                        }
                        manager.addTask(title, description, priority, deadline);
                        break;
                    case 3:
                        manager.removeExpiredTasks();
                        break;
                    case 4:
                        manager.saveTasks();
                        running = false;
                        break;
                    default:
                        System.out.println("Неверный выбор. Попробуйте снова.");
                }
            } else {
                System.out.println("Неверный ввод. Пожалуйста, введите число.");
                scanner.next();
            }
        }
        scanner.close();
    }
}
