// 22. Student class with 3 objects  (StudentDemo.java)
class Student {
    int id;
    String name;
    double marks;

    Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Marks: " + marks);
    }
}

public class StudentDemo {
    public static void main(String[] args) {
        Student s1 = new Student(1, "Rahim", 85.5);
        Student s2 = new Student(2, "Karim", 78.0);
        Student s3 = new Student(3, "Sumi", 92.25);
        s1.display();
        s2.display();
        s3.display();
    }
}