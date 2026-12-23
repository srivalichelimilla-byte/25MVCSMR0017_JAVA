package week2;


class Student{
    int id;
    String name;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class StudentExample {
    public static void main(String[] args) {
        Student obj= new Student(20,"srivalli");
        System.out.println(obj.id);
        System.out.println(obj.name);

    }
}