
import java.util.Objects;
import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;

public class Main{
    public static void main(String[] args){
        Map<String, Calendar> months = new HashMap<>();
        Scanner in = new Scanner(System.in);
        String stop = "No";
        while(Objects.equals(stop, "No")) {
            try {

                System.out.print("Input name of month:");
                String name_of_month = in.nextLine();

                Calendar month = new Calendar(name_of_month);
                months.put(name_of_month, month);


                System.out.print("Input number of day in " + name_of_month + ": ");
                int number = in.nextInt();
                in.nextLine();

                System.out.println("Name of day: " + months.get(name_of_month).GetDayOfMonth(number));

                System.out.print("Input name of day in " + name_of_month + ":");
                String name_of_day = in.nextLine();

                System.out.println("Number of days, that have name " + name_of_day + ": ");
                for (int i = 0; i < months.get(name_of_month).GetDatesOfDay(name_of_day).size(); i++) {
                    System.out.println(months.get(name_of_month).GetDatesOfDay(name_of_day).get(i));
                }

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
            System.out.print("Do you want to stop?(Yes/No): ");
            stop = in.nextLine();
        }

    }

}

