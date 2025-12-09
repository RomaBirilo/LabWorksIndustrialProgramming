import java.time.DateTimeException;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


public class Calendar {

    private Data data = new Data();
    private String name_of_month;

    Calendar(String name_of_month){
        try {
            this.name_of_month = name_of_month.toUpperCase();
            data.Month(Month.valueOf(this.name_of_month).getValue());
        }
        catch(IllegalArgumentException e){
            throw new IllegalArgumentException(e.getMessage());
        }
        catch(DateTimeException e){
            throw new IllegalArgumentException("Incorrect date");
        }
    }

    public void SetMonth(String name_of_month){
        try {
            if (this.name_of_month.isEmpty()) {
                this.name_of_month = name_of_month.toUpperCase();
                data.Month(Month.valueOf(this.name_of_month).getValue());
            }
        }
        catch (IllegalArgumentException e){
            throw new IllegalArgumentException(e.getMessage());
        }
    }

    public String GetDayOfMonth(int number_of_day){
        try{return data.GetDay(number_of_day);}
        catch(IllegalArgumentException e){throw new IllegalArgumentException(e.getMessage());}

    }

    public String GetNameOfMonth(){
        return name_of_month;
    }

    public List<Integer> GetDatesOfDay(String name_of_day){
        try {
            List<Integer> dates = new ArrayList<>();
            for (int i = 0; i < data.GetDays().length; i++) {
                if (Objects.equals(data.GetDays()[i].toString(), name_of_day.toUpperCase())) {
                    dates.add(i + 1);
                }
            }
            return dates;
        }
        catch(ArrayIndexOutOfBoundsException e){
            throw new IllegalArgumentException("Array out of range");
        }

    }


}
