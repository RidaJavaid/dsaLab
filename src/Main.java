import java.util.*;
class Student {
    int id;
    String name;
    double cgpa;
    public Student(int id, String name, double cgpa) {
        this.id = id;
        this.name = name;
        this.cgpa = cgpa;
    }
    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", CGPA: " + cgpa;
    }
}

public class Main {
    public static void main(String[] args) {
        HashMap<Integer, Student> students = new HashMap<>();

        students.put(101, new Student(101, "Hamza", 3.5));
        students.put(102, new Student(102, "Ali", 3.8));
        students.put(103, new Student(103, "Basit", 3.5));
        students.put(104, new Student(104, "Zain", 3.6));

        System.out.println("Student Records:");
        for (Map.Entry<Integer, Student> entry : students.entrySet()) {
            System.out.println("Key: " + entry.getKey() + " -> " + entry.getValue());
        }
    }
}
