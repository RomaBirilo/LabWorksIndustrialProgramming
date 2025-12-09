// Бирило Роман
import java.util.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args){
       Map<String, MarkBook> students = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader("input.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] words = line.split(" ");

                if(!students.containsKey(words[0])){
                    MarkBook book = new MarkBook(words);
                    students.put(words[0], book);
                }
                else{
                    students.get(words[0]).NewSubject(words);
                }
            }
        }
        catch (IOException e) {
            e.printStackTrace();
        }
        catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        Student stud = new Student();
        try {
            stud.AveragePerGroup(students);
            stud.ShowAvgPerGroup();
            System.out.println(" ");
            stud.AveragePerStudent(students);
            stud.ShowAvgPerStudent();
            stud.CountOfPoorAndExcellentStudents(students);
            stud.WriteAvgPerGroup();
            stud.WriteAvgPerStudent();
            stud.WriteCountOfPoorAndExcellentStudents();
        }
        catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

    }
}
