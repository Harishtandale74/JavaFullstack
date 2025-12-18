class Student {
    String name;
    int age;
    String gender;
}

public class busy {
    public static void main(String[] args) {

        // Creating object without assigning values
        Student s1 = new Student();

        System.out.println("Before assigning values:");
        System.out.println("Name   : " + s1.name);
        System.out.println("Age    : " + s1.age);
        System.out.println("Gender : " + s1.gender);

        // Assigning values
        s1.name = "Harish";
        s1.age = 21;
        s1.gender = "Male";

        System.out.println("\nAfter assigning values:");
        System.out.println("Name   : " + s1.name);
        System.out.println("Age    : " + s1.age);
        System.out.println("Gender : " + s1.gender);
    }
}
