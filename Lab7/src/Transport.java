import java.io.*;
import java.time.Instant;

abstract class Transport implements Serializable {
    protected static final long serialVersionUID = 1L;
    protected String name;
    protected int interval;
    protected int routeNumber;
    protected boolean isBroken;
    protected final Instant createTime = Instant.now();

    Transport(String name, int interval, int routeNumber){
        this.name =name;
        this.interval = interval;
        this.routeNumber = routeNumber;
        this.isBroken = false;
    }
    public abstract void move();

    public void breakdown() {
        this.isBroken = true;
        System.out.println("The " + name + " on the " + routeNumber +  " rote is broken ");
    }

    public boolean isBroken() {
        return isBroken;
    }

    public int getInterval() {
        return interval;
    }

    public int getRouteNumber() {
        return routeNumber;
    }
    public String getName(){
        return name;
    }

    public void SetInterval(int new_interval){
        this.interval = new_interval;
    }

    public Instant getCreateTime(){
        return createTime;
    }
}
