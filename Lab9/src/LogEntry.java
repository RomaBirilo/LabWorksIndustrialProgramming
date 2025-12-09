import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;

public class LogEntry {

    private final Map<LocalDate, List<Appointment>> records = new HashMap<>();
    private final LocalTime startTime = LocalTime.of(9, 0);
    private final LocalTime endTime   = LocalTime.of(17, 0);
    private final int stepMinutes = 30;

    public synchronized boolean isTimeBusy(LocalDate date, LocalTime time) {
        List<Appointment> day = records.getOrDefault(date, Collections.emptyList());
        return day.stream().anyMatch(a -> a.getTime().equals(time));
    }

    public synchronized boolean isTimeBusy(String dateStr, String timeStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            LocalDate date = LocalDate.parse(dateStr, formatter);
            LocalTime time = LocalTime.parse(timeStr);
            List<Appointment> day = records.getOrDefault(date, Collections.emptyList());
            return day.stream().anyMatch(a -> a.getTime().equals(time));
        }
        catch (DateTimeParseException e){
            throw new IllegalArgumentException("Error");
        }
    }


    public synchronized boolean addAppointment(Appointment appointment) {
        LocalDate date = appointment.getDate();
        LocalTime time = appointment.getTime();

        if (isTimeBusy(date, time))
            return false;

        records.putIfAbsent(date, new ArrayList<>());
        records.get(date).add(appointment);
        return true;
    }


    public synchronized List<LocalTime> getFreeSlots(LocalDate date) {
        List<LocalTime> free = new ArrayList<>();

        for (LocalTime t = startTime; t.isBefore(endTime); t = t.plusMinutes(stepMinutes)) {
            if (!isTimeBusy(date, t))
                free.add(t);
        }
        return free;
    }

    public synchronized List<Appointment> getAppointments(LocalDate date) {
        return new ArrayList<>(records.getOrDefault(date, Collections.emptyList()));
    }

    public synchronized List<Appointment> getAppointments(String dateStr) {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            LocalDate date = LocalDate.parse(dateStr, formatter);
            return new ArrayList<>(records.getOrDefault(date, Collections.emptyList()));
        }
        catch (DateTimeParseException e){
            throw new IllegalArgumentException("Error");
        }
    }

    public String listToString (List<LocalTime> times){
        return times.toString();
    }

    public LocalDate stringToDate(String datestring){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        try{
            return LocalDate.parse(datestring, formatter);
        }
        catch(DateTimeParseException e){
            throw new IllegalArgumentException("Error");
        }
    }


}
