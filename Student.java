
public class Student {
    private int rollno;
    private String name;
    private String address;

    public Student(int rollno, String name, String address) {
        this.rollno = rollno;
        this.name = name;
        this.address = address;
    }

    // A getter method to get roll number
    public int get_rollno() {
        return rollno;
    }

    // A getter method to get name
    public String get_name() {
        return name;
    }

    // A getter method to get address
    public String get_address() {
        return address;
    }

    // A method to convert Student objects to string
    @Override
    public String toString(){
        return "Roll No: " + rollno + ", Name: " + name + ", Address: " + address;
    }



}