import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        // Creating an ArrayList to store student objects
        ArrayList<Student> students = new ArrayList<>();
        
        // Creating 4 student objects and adding them to the arraylist
        students.add(new Student(100, "Omer Manofaly", "123 Colrado Blvd"));
        students.add(new Student(100, "Michael Adams", "645 Denver Ave"));
        students.add(new Student(104, "Jessica McNeal", "789 Aurora Ct"));
        students.add(new Student(101, "Ann Stewart", "261 Benton St"));
        
        System.out.println("List of students:");
        printStudents(students);
        System.out.println("============================================================");
        
        // Sorting by name using selection sort
        SelectionSort.sort(students, new SortByName());
        System.out.println("\nStudents Sorted by Name:");
        printStudents(students);
        System.out.println("============================================================");
        
        // Sorting by roll number using selection sort
        SelectionSort.sort(students, new SortByRollno());
        System.out.println("\nStudents Sorted by Roll Number:");
        printStudents(students);
        System.out.println("============================================================");
    }
    
    // A method to display all students
    public static void printStudents(ArrayList<Student> students) {
        for (Student student : students) {
            System.out.println(student);
        }
    }
}