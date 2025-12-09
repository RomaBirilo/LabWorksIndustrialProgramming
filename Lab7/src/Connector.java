import java.util.List;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.IOException;

public class Connector {

    public static void WriteToFile(String filename, List<Transport> transports) {
        if(filename.isEmpty())
            throw new IllegalArgumentException("Name of of file mustn't ba empty");
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(transports);
            System.out.println("Your information has been written successfully to the file: " + filename);
        }
        catch (IOException e) {
            throw new IllegalArgumentException("Error: " + e.getMessage());
        }
        catch(OutOfMemoryError e){
            throw new IllegalArgumentException("You out of memory");
        }
    }

    public static List<Transport> ReadFromFile(String filename){
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))){
            List<Transport> transports = (List<Transport>) ois.readObject();
            System.out.println("Your information has been read successfully from file: " + filename);
            return transports;
        }
        catch(IOException | ClassNotFoundException e){
            throw new IllegalArgumentException("Error: " + e.getMessage());
        }
        catch(OutOfMemoryError e){
            throw new IllegalArgumentException("You out of memory");
        }
    }

    public static void AddToFile(String filename, Transport transport){
        List<Transport> transports = ReadFromFile(filename);
        transports.add(transport);
        WriteToFile(filename, transports);
    }
}
