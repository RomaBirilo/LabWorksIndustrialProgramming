import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) {
        int port = 5000;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Сервер запущен. Ожидаю подключение...");

            Socket clientSocket = serverSocket.accept();
            System.out.println("Клиент подключился!");


            BufferedReader in = new BufferedReader(
                    new InputStreamReader(clientSocket.getInputStream())
            );
            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);

            LogEntry log = new LogEntry();
            String date = null;

            while(true) {
                String response;
                response = in.readLine();
                switch(response) {
                    case "1":
                        while (true) {
                            date = in.readLine();
                            if(date.equals("MakeAllReserved")) {
                                out.println("[]");
                                continue;
                            }
                            try {
                                out.println(log.listToString(log.getFreeSlots(log.stringToDate(date))));
                            }
                            catch (IllegalArgumentException e) {
                                out.println(e.getMessage());
                                continue;
                            }
                            break;
                        }
                        while (true) {
                            try {
                                String time = in.readLine();
                                if (log.isTimeBusy(date, time))
                                    throw new IllegalArgumentException("Error");
                                else
                                    out.println("OK");

                                String appointmentData = in.readLine();
                                Appointment appointment = Appointment.fromString(appointmentData);
                                if (log.addAppointment(appointment)) {
                                    out.println("Запись успешно добавлена: " + appointment);
                                } else {
                                    out.println("Ошибка: время уже занято!");
                                }
                            }
                            catch (IllegalArgumentException e) {
                                out.println(e.getMessage());
                                continue;
                            }
                            break;
                        }
                        break;
                    case "2":
                        date = in.readLine();
                        try{
                            for(Appointment app : log.getAppointments(date))
                                out.println(app);
                            out.println("END");
                        }
                        catch (IllegalArgumentException e) {
                            out.println(e.getMessage());
                        }
                        break;
                    case "3":
                        clientSocket.close();
                        System.out.println("Сервер завершил работу.");
                        return;
                }
            }
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
}
