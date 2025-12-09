import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Appointment {


    private LocalDate date;
    private LocalTime time;
    private String name;
    private String phone;
    private String complaint;

    public Appointment(LocalDate date, LocalTime time, String name, String phone, String complaint) {
        this.date = date;
        this.time = time;
        this.name = name;
        this.phone = phone;
        this.complaint = complaint;
    }


    public LocalDate getDate() {
        return date;
    }

    public LocalTime getTime() {
        return time;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getComplaint() {
        return complaint;
    }

    public static Appointment fromString(String data) {
        String[] parts = data.split(",");
        if (parts.length != 5) {
            throw new IllegalArgumentException("Некорректный формат строки: " + data);
        }

        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate date = LocalDate.parse(parts[0], dateFormatter);
        LocalTime time = LocalTime.parse(parts[1]);

        String name = parts[2];
        String phone = parts[3];
        String complaint = parts[4];

        return new Appointment(date, time, name, phone, complaint);
    }

    @Override
    public String toString() {
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return date.format(dateFormatter) + " | " + time + " | " + name + " (" + phone + ") | " + complaint;
    }
}
