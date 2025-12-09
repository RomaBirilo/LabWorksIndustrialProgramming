import java.util.*;
public class Main {
    public static void main(String[] args){
        try {
            Scanner in = new Scanner(System.in);
            System.out.print("Input coordinates for ellipse(x,x_center,y_center,a,b,color): ");
            Ellipse ellipse = new Ellipse(in.nextLine());
            System.out.print("Input coordinates for hyperbola(x,x_center,y_center,a,b,color): ");
            Hyperbola hyperbola = new Hyperbola(in.nextLine());
            System.out.println("Y coordinate for ellipse = " + ellipse.ResolveFunction());
            System.out.println("Y coordinate for hyperbola = " + hyperbola.ResolveFunction());
            System.out.println("All ellipse's coordinates:" + ellipse.toString());
            System.out.println("All hyperbola's coordinates:" + hyperbola.toString());


            Ellipse ellipse_to_compare = new Ellipse(1);
            Hyperbola hyperbola_to_compare = new Hyperbola(1);

            System.out.print("All ellipse_to_compare's coordinates:");
            for(Object field: ellipse_to_compare) {
                System.out.print(field);
                System.out.print(",");
            }
            System.out.println();
            System.out.print("All hyperbola_to_compare's coordinates:");
            for(Object field: hyperbola_to_compare) {
                System.out.print(field);
                System.out.print(",");
            }
            System.out.println();
            ellipse.compareTo(ellipse_to_compare);
            hyperbola.compareTo(hyperbola_to_compare);

            ellipse.showCompare(ellipse, ellipse_to_compare);
            hyperbola.showCompare(hyperbola, hyperbola_to_compare);

            List<Ellipse> ellipses = new ArrayList<>();
            ellipses.add(new Ellipse(3, 0, 0, 1, 1, "red"));
            ellipses.add(new Ellipse(1,  0, 0, 2, 2, "blue"));
            ellipses.add(new Ellipse(4, 0, 0, 3, 3, "green"));

            Ellipse comparator = new Ellipse();
            comparator.setMode(1);
            Collections.sort(ellipses,comparator);
            System.out.println("Sort for ellipses:");
            for (Ellipse e : ellipses) {
                System.out.println(e);
            }

            List<Hyperbola> hyperboles = new ArrayList<>();
            hyperboles.add(new Hyperbola(3, 0, 0, 1, 1, "red"));
            hyperboles.add(new Hyperbola(1,  0, 0, 2, 2, "blue"));
            hyperboles.add(new Hyperbola(4, 0, 0, 3, 3, "green"));

            Hyperbola comparator2 = new Hyperbola();
            comparator2.setMode(1);
            Collections.sort(hyperboles,comparator2);
            System.out.println("Sort for hyperboles:");
            for (Hyperbola e : hyperboles) {
                System.out.println(e);
            }
        }
        catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }
}