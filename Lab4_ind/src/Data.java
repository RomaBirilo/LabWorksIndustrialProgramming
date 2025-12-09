import java.time.*;

public class Data {

    private final int year = LocalDate.now().getYear();
    private int month;
    private DayOfWeek[] days;

    public void Month(int month){
        try{
            this.month=month;
            LocalDate date = LocalDate.of(year, month, 1);
            int length = date.lengthOfMonth();
            this.days = new DayOfWeek[length];
            for (int i = 0; i < length; i++) {
                days[i] = LocalDate.of(year, month, i + 1).getDayOfWeek();
            }
        }
        catch(DateTimeException e){
            throw new IllegalArgumentException("Incorrect date");
        }
    }

    public String GetDay(int number_of_day){
        try {
            return days[number_of_day - 1].toString();
        }
        catch(ArrayIndexOutOfBoundsException e){
            throw new IllegalArgumentException("Array out of range");
        }
    }

    public DayOfWeek[] GetDays(){
        return days;
    }


}
