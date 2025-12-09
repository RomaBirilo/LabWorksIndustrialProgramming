public class Trolleybus extends Transport{
    Trolleybus(String name, int interval, int routeNumber){
        if(name.isEmpty()) {
            throw new IllegalArgumentException ("The name mustn't be empty");
        }
        if(interval <= 0 || routeNumber <=0 )
            throw new IllegalArgumentException("Interval and route number must be positive");
        super(name, interval, routeNumber);
    }

    @Override
    public void move(){
        if (!isBroken) {
            System.out.println(name +  " moves on the " + routeNumber + " route with the interval " + interval + " min");
        }
        else {
            System.out.println( name + " on the route " + routeNumber + " isn't working now(breakdown).");
        }
    }
}
