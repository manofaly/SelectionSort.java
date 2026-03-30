import java.util.Comparator;

public class SortByRollno implements Comparator<Student> {
    
    @Override
    public int compare(Student s1, Student s2) {
        if (s1.get_rollno() < s2.get_rollno()) {
            return -1;
        } else if (s1.get_rollno() > s2.get_rollno()) {
            return 1;
        } else {
            return 0;
        }
    }
}