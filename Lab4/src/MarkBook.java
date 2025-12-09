//Бирило Роман

import java.util.HashMap;
import java.util.Map;
public class MarkBook {

    private String surname;
    private String name;
    private String father_name;
    private int grade;
    private int group;
    private Map<String, Session> session = new HashMap<>();

    public class Session {
        private int session_number;
        private String subject_name;
        private int mark;

        public int GetSessionNumber() {
            return session_number;
        }

        public String GetSubjectName() {
            return subject_name;
        }

        public int GetMark() {
            return mark;
        }

        public  void SetSessionNumber(int session_number) {
            this.session_number = session_number;
        }

        public  void SetSubjectName(String subject_name) {
            this.subject_name = subject_name;
        }

        public  void SetMark(int mark) {
            this.mark = mark;
        }
    }


    MarkBook(){}

    MarkBook(String[] words){
        try {
            if(words.length==0)
                throw new IllegalArgumentException("Array shouldn't be empty");
            surname = words[0];
            name = words[1];
            father_name = words[2];
            grade = Integer.parseInt(words[3]);
            group = Integer.parseInt(words[4]);
            Session one_subject = new Session();
            one_subject.session_number = Integer.parseInt(words[5]);
            one_subject.subject_name = words[6];
            one_subject.mark = Integer.parseInt(words[7]);
            session.put(one_subject.subject_name, one_subject);
        }
        catch (ArrayIndexOutOfBoundsException e){
            throw new IllegalArgumentException("List out of range");
        }
        catch (IllegalArgumentException e){
            throw new IllegalArgumentException(e.getMessage());
        }
    }

    public void NewSubject(String[] words){
        Session one_subject = new Session();
        one_subject.session_number = Integer.parseInt(words[5]);
        one_subject.subject_name = words[6];
        one_subject.mark = Integer.parseInt(words[7]);
        session.put(one_subject.subject_name, one_subject);
    }



    public String GetSurname() {
        return surname;
    }

    public String GetName() {
        return name;
    }

    public String GetFathername() {
        return father_name;
    }

    public int GetGrade() {
        return grade;
    }

    public int GetGroup() {
        return group;
    }



    public int GetSessionNumber(String subject_name) {
        return session.get(subject_name).session_number;
    }

    public int GetMark(String subject_name) {
        return session.get(subject_name).mark;
    }

    public double[] GetMark() {
        double[] sum = new double[2];
        for(Session sname: session.values()){
            sum[0] += sname.mark;
            sum[1]++;
        }
        return sum;
    }
}