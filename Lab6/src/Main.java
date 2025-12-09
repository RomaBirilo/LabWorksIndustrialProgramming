import java.util.Scanner;
import java.util.ArrayList;

public class Main{
    public static void main(String[] args){
        ArrayList<Transport> transports = new ArrayList<>();
        String ch = "yes";
        Scanner in = new Scanner(System.in);

            while ("yes".equals(ch)) {
                System.out.println("Select which transport you want to create:");
                System.out.println("1.Bus(route number: 1-9)");
                System.out.println("2.Trolleybus(route number: 10-19)");
                System.out.println("3.Tram(route number: 20-29)");
                System.out.print("Input number of transport(1,2,3), interval and route number:");
                int num = in.nextInt();
                int interval = in.nextInt();
                int route_num = in.nextInt();

                try {
                    switch (num) {
                        case 1:
                            transports.add(new Bus("Bus", interval, route_num));
                            break;
                        case 2:
                            transports.add(new Trolleybus("Trolleybus", interval, route_num));
                            break;
                        case 3:
                            transports.add(new Tram("Tram", interval, route_num));
                            break;
                    }
                }
                catch(IllegalArgumentException e){
                    System.out.println(e.getMessage());
                }

                System.out.print("Do you want to continue(yes/no):");
                in.nextLine();
                ch = in.nextLine();
            }

        System.out.println("Your's transports:");
        for (Transport tr : transports) {
            System.out.println(tr.getName() + " " + tr.getInterval() + " " + tr.getRouteNumber());
        }
        System.out.print("Select which one of them you want to break and write down the number of it's route:");
        int route_num = in.nextInt();
        boolean first = true;
        for (Transport tr : transports) {

            if(first && tr.getRouteNumber() == route_num){
                tr.breakdown();
                first = false;
            }
            else if(tr.getRouteNumber() == route_num){
                tr.SetInterval(tr.getInterval() + 5);
            }
        }
        System.out.println("Your's transports:");
        for (Transport tr : transports) {
            if(tr.isBroken)
                System.out.println(tr.getName() + " " + tr.getInterval() + " " + tr.getRouteNumber() + "(broken)");
            else
                System.out.println(tr.getName() + " " + tr.getInterval() + " " + tr.getRouteNumber());
        }

        try {
            System.out.print("Input name of file in which your transports will be written:");
            in.nextLine();
            String filename = in.nextLine();
            Connector.WriteToFile(filename, transports);
            ArrayList<Transport> transports_from_file = new ArrayList<>();
            transports_from_file = (ArrayList<Transport>) Connector.ReadFromFile(filename);
            System.out.println("Your transport from file: " + filename);
            for (Transport tr : transports_from_file) {
                System.out.println(tr.getName() + " " + tr.getInterval() + " " + tr.getRouteNumber());
            }
        }
        catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }

}
