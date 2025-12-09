// Бирило Роман
import java.util.Map;
import java.util.HashMap;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Student {

    private double[][] avgpergroup = new double[4][13];
    private Map<String, Double> avgperstudent = new HashMap<>();
    private int excellent_student_count;
    private int poor_student_count;

    public void AveragePerGroup(Map<String, MarkBook> students){
        double count=0, sum=0;
        try {
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 13; j++) {
                    for (MarkBook stud : students.values()) {
                        if (stud.GetGrade() == i + 1 && stud.GetGroup() == j + 1) {
                            double[] marks = new double[2];
                            marks = stud.GetMark();
                            sum += marks[0];
                            count += marks[1];
                        }
                    }
                    if (count != 0)
                        avgpergroup[i][j] = (sum / count);
                    sum = 0;
                    count = 0;
                }
            }
        }
        catch(NullPointerException e){
            throw new IllegalArgumentException("Найден несуществующий ключ");
        }
        catch(ArithmeticException e){
            throw new IllegalArgumentException("Деление на ноль");
        }
    }

    public void AveragePerStudent(Map<String, MarkBook> students){
        try {
            for (String stud : students.keySet()) {
                double[] marks = new double[2];
                marks = students.get(stud).GetMark();
                avgperstudent.put(stud, marks[0] / marks[1]);
            }
        }
        catch(NullPointerException e){
            throw new IllegalArgumentException("Найден несуществующий ключ");
        }
        catch(ArithmeticException e){
            throw new IllegalArgumentException("Деление на ноль");
        }
    }

    public void CountOfPoorAndExcellentStudents(Map<String, MarkBook> students){
        try {
            if (avgperstudent.isEmpty())
                AveragePerStudent(students);
            for (double mark : avgperstudent.values()) {
                if (Math.round(mark) == 10 || Math.round(mark) == 9) {
                    excellent_student_count++;
                } else if (Math.round(mark) == 4) {
                    poor_student_count++;
                }
            }
        }
        catch(NullPointerException e){
            throw new IllegalArgumentException("Найден несуществующий ключ");
        }
        catch(IllegalArgumentException e){
            throw new IllegalArgumentException(e.getMessage());
        }
        System.out.println("Count of excellent students: " + excellent_student_count);
        System.out.println("Count of poor students: " + poor_student_count);
    }

    public void ShowAvgPerGroup(){
        System.out.println("Average mark per group");
        for (int i=0; i < 4; i++){
            for (int j=0; j < 13; j++){
                if(avgpergroup[i][j]!=0)
                    System.out.println((i+1) + " grade "+ (j+1) + " group:"+ avgpergroup[i][j]);
            }
        }
    }

    public void ShowAvgPerStudent(){
        System.out.println("Average mark per student");
        for(String stud: avgperstudent.keySet()){
            System.out.println("Student name: " + stud + ", average mark: " + avgperstudent.get(stud));
        }
    }

    public void WriteAvgPerGroup(){
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("output.txt",true))) {
            bw.write("Average mark per group");
            bw.newLine();
            for (int i=0; i < 4; i++){
                for (int j=0; j < 13; j++){
                    if(avgpergroup[i][j]!=0) {
                        bw.write((i + 1) + " grade " + (j + 1) + " group:" + avgpergroup[i][j]);
                        bw.newLine();
                    }
                }
            }
        }
        catch (IOException e) {
            throw new IllegalArgumentException("Ошибка открытия файла");
        }
    }

    public void WriteAvgPerStudent(){
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("output.txt",true))) {
            bw.write("Average mark per student");
            bw.newLine();
            for(String stud: avgperstudent.keySet()){
                bw.write("Student name: " + stud + ", average mark: " + avgperstudent.get(stud));
                bw.newLine();
            }
        }
        catch (IOException e) {
            throw new IllegalArgumentException("Ошибка открытия файла");
        }

    }

    public void WriteCountOfPoorAndExcellentStudents(){
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("output.txt",true))) {
            bw.write("Count of excellent students: " + excellent_student_count);
            bw.newLine();
            bw.write("Count of poor students: " + poor_student_count);
        }
        catch (IOException e) {
            throw new IllegalArgumentException("Ошибка открытия файла");
        }
    }

}
