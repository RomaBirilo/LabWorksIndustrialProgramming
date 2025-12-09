import java.util.*;
public class Hyperbola implements Function, Comparable<Hyperbola>, Comparator<Hyperbola>, Iterable<Object>{

    private String color="White";
    private double x;
    private double y;
    private double x_center=0;
    private double y_center=0;
    private double a=1;
    private double b=1;
    private int mode;

    Hyperbola(){}
    Hyperbola(double x){
        this.x = x;
    }

    Hyperbola(double x, double x_center, double y_center, double a, double b, String color ){
        this.x = x;
        this.x_center = x_center;
        this.y_center = y_center;
        try {
            if (a != 0 && b != 0) {
                this.a = a;
                this.b = b;
            } else
                throw new IllegalArgumentException("a and b axle shafts shouldn't be equal zero");
        }
        catch(IllegalArgumentException e){
            throw new IllegalArgumentException(e.getMessage());
        }
        this.color = color;
    }

    Hyperbola(String fields){
        String[] fields_arr = fields.split(",");
        try {
            this.x = Double.parseDouble(fields_arr[0]);
            this.x_center = Double.parseDouble(fields_arr[1]);
            this.y_center = Double.parseDouble(fields_arr[2]);
            this.a = Double.parseDouble(fields_arr[3]);
            this.b = Double.parseDouble(fields_arr[4]);
            this.color = fields_arr[5];
        }
        catch (ArrayIndexOutOfBoundsException e){
            throw new IllegalArgumentException("List out of range");
        }
    }


    @Override
    public double ResolveFunction() {
        this.y = y_center + Math.sqrt(Math.pow(b,2)*(Math.pow(x-x_center,2)/Math.pow(a,2)-1));
        if(Double.isNaN(y))
            System.out.println("This point doesn't depend to hyperbola");
        return this.y;
    }

    @Override
    public int compareTo(Hyperbola other) {
        int res = Double.compare(this.x, other.x);
        if(res<0)
            System.out.println("Your's hyperbola x coordinate less");
        if(res==0)
            System.out.println("Your's hyperbola x coordinate equal");
        if(res>0)
            System.out.println("Your's hyperbola x coordinate greater");
        return 0;
    }

    public void setMode(int mode) {
        this.mode = mode;
    }

    @Override
    public int compare(Hyperbola e1, Hyperbola e2) {
        switch (this.mode) {
            case 1: return Double.compare(e1.x, e2.x);
            case 2: return  Double.compare(e1.y, e2.y);
            case 3: return  Double.compare(e1.x_center, e2.x_center);
            case 4: return Double.compare(e1.y_center, e2.y_center);
            case 5: return Double.compare(e1.a, e2.a);
            case 6: return Double.compare(e1.b, e2.b);
            default: return 0;
        }
    }
    public void showCompare(Hyperbola e1, Hyperbola e2){
        System.out.println("Select field to compare:");
        System.out.println("1.x coordinate");
        System.out.println("2.y coordinate");
        System.out.println("3.x center coordinate");
        System.out.println("4.y center coordinate");
        System.out.println("5. a axle shaft");
        System.out.println("6. b axle shaft");
        System.out.print("Input number:");
        int num,res;
        Scanner in = new Scanner(System.in);
        num = in.nextInt();
        this.setMode(num);
        res = this.compare(e1 , e2);
        if(res<0)
            System.out.println("Your hyperbola less");
        if(res==0)
            System.out.println("Your hyperbola equal");
        if(res>0)
            System.out.println("Your hyperbola greater");
    }
    @Override
    public Iterator<Object> iterator() {
        List<Object> fields = Arrays.asList(x, y, x_center, y_center, a, b, color);
        return fields.iterator();
    }

    public String toString(){
        String fields_string="";
        fields_string+=Double.toString(x);fields_string+=",";
        fields_string+=Double.toString(y);fields_string+=",";
        fields_string+=Double.toString(x_center);fields_string+=",";
        fields_string+=Double.toString(y_center);fields_string+=",";
        fields_string+=Double.toString(a);fields_string+=",";
        fields_string+=Double.toString(b);fields_string+=",";
        fields_string+=color;
        return fields_string;
    }
}
