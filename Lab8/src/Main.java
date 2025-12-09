import java.util.*;
import java.io.*;
class Main{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Input name of file:");
        String file_name = in.nextLine();
        System.out.print("Input index(region/payment/payment_date):");
        String ind = in.nextLine();
        try (TVSubscriberStore store = new TVSubscriberStore(file_name, ind)) {
            List<TVSubscriber> subscribers = Arrays.asList(
                    new TVSubscriber("Ivan", "North", "Addr1", "111", "C001", "2023-01-01", "100", "2023-06-01"),
                    new TVSubscriber("Petr", "South", "Addr2", "222", "C002", "2023-02-01", "200", "2023-06-15"),
                    new TVSubscriber("Olga", "North", "Addr3", "333", "C003", "2023-03-01", "100", "2023-07-01"),
                    new TVSubscriber("Anna", "East", "Addr4", "444", "C004", "2023-04-01", "150", "2023-06-05"),
                    new TVSubscriber("Sergey", "South", "Addr5", "555", "C005", "2023-05-01", "200", "2023-07-10")
            );

            store.WriteToFile(subscribers);
            store.RebuildIndex();
            System.out.println("Output:");
            for(TVSubscriber s : store.ReadFromFile()){
                System.out.println(s.toString());
            }

            System.out.println("Output by increase key:");
            for(TVSubscriber s : store.GetByOrderIndex(true)){
                System.out.println(s.toString());
            }

            System.out.println("Output by decrease key:");
            for(TVSubscriber s : store.GetByOrderIndex(false)){
                System.out.println(s.toString());
            }
            System.out.print("Input ind for equal:");
            ind = in.nextLine();
            System.out.println("--- find equal " + ind + " ---");
            for(TVSubscriber s : store.FindByIndex(ind)){
                System.out.println(s.toString());
            }
            System.out.println("--- find greater than " + ind + " (strict) ---");
            for(TVSubscriber s : store.FindByIndexGreater(ind, false)){
                System.out.println(s.toString());
            }
            System.out.print("Input ind for less:");
            ind = in.nextLine();
            System.out.println("--- find less or equal"+  ind +" ---");
            for(TVSubscriber s : store.FindByIndexGreater(ind, true)){
                System.out.println(s.toString());
            }
            System.out.print("Input index you want to delete:");
            ind = in.nextLine();
            System.out.println("Delete by index" + ind);
            store.DeleteByIndex(ind);
            store.RebuildIndex();
            System.out.println("After deleted");
            for(TVSubscriber s : store.ReadFromFile()){
                System.out.println(s.toString());
            }

        }
        catch (IllegalArgumentException | IOException | ClassNotFoundException e ) {
            System.out.println(e.getMessage());
        }
    }

}
