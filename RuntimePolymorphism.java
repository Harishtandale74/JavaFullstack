public class RuntimePolymorphism {
    public static void main(String[] args) {

        // Teacher t;
        // t = new Teacher();
        //  t.teach();
        // t = new JavaTeacher();
        //  t.teach();
        // t = new AptitudeTeacher();
        //  t.teach();
        // t = new TestingTrainerTeacher();
        // t.teach();
        // Teacher teacher = new Teacher();
        // Teacher teacher1 = new JavaTeacher();
        // Teacher teacher2 = new AptitudeTeacher();
        // Teacher teacher3 = new TestingTrainerTeacher();
        // teacher.teach();
        // teacher1.teach();
        // teacher2.teach();
        // teacher3.teach();
        displayTeaching(new Teacher());
        displayTeaching(new JavaTeacher());
        displayTeaching(new AptitudeTeacher());
        displayTeaching(new TestingTrainerTeacher());
    }
    static void displayTeaching(Teacher t) {
    t.teach();
}
}


class Teacher {

    void teach() {
        System.out.println("teaches according to the their passion");
    }
}

class JavaTeacher extends Teacher {

    void teach() {
        System.out.println("teaches advanced java");
    }
}

class AptitudeTeacher extends Teacher {

    void teach() {
        System.out.println("teaches aptitude");
    }
}

class TestingTrainerTeacher extends Teacher {

    void teach() {
        System.out.println("teaches testing tools");
    }
}






//in the above program polymorphism is not acheved bcz of type coupling 
// process of refering to a  child type refering to a child type object also 

//type coupling
//Teacher teacher1 = new JavaTeacher(); //type coupling
//process of refering to a parent type refering to a child type object
//type coupling example
//Teacher teacher = new Teacher(); //type coupling
//Teacher teacher2 = new AptitudeTeacher(); //type coupling
//Teacher teacher3 = new TestingTrainerTeacher(); //type coupling

//this is three is to three and one is to one relationship-- there for polymorphism is not acheived
//to acheive polymorphism we need one to many relationship


//in the above program same varaible Teacher is able to behave like a java teacher aptitude teacher and testing trainer teacher
//since this is one to many relationship polymorphism we can say polymorphism is acheived
//polymorphic version with flexibility with code reduction 

//lose coupling  
//example of loose coupling refers parent type refering to child type object
//Teacher teacher = new Teacher(); //loose coupling
//Teacher teacher1 = new JavaTeacher(); //loose coupling
//Teacher teacher2 = new AptitudeTeacher(); //loose coupling
//Teacher teacher3 = new TestingTrainerTeacher(); //loose coupling

//how it decided which method is to be called
//based on the object type not the reference type
//hence its called runtime polymorphism
//method overriding
//dynamic method dispatch
//late binding
//compile time polymorphism
//method overloading
//early binding
//static method dispatch



//limitations of parent type refering to child type object
//1. parent class reference variable can access only parent class membersv-- by using it we cannot access child class members or specilized method however we want 
//if we want to access child class members we need to down casting - down casting refers to converting parent type to child type
//2. to access child class members we need to do type casting 

//downcasting is valid for only single statement


//3. downcasting is not safe always it may throw ClassCastException at runtime
//4. to avoid ClassCastException we need to use instanceof operator
//5. instanceof operator is used to check whether the object is of the given type or not
//6. instanceof operator returns boolean value true or false
//7. instanceof operator is used with reference variable and class name
//8. syntax: reference variable instanceof class name

//example of parent type refering to child type object with downcasting
//Teacher teacher = new JavaTeacher(); //loose coupling
//teacher.teach(); //teaches advanced java
//JavaTeacher javaTeacher = (JavaTeacher) teacher; //downcasting
//javaTeacher.teach(); //teaches advanced java
//javaTeacher.teachJava(); //teaches java basics


//javaTeacher.teachJava(); //CTE: cannot find symbol
//class JavaTeacher extends Teacher {
//    void teach() {
//        System.out.println("teaches advanced java");
//    }
//    void teachJava() {
//        System.out.println("teaches java basics");
//    }
//}

//example of instanceof operator
//Teacher teacher = new JavaTeacher(); //loose coupling
//if (teacher instanceof JavaTeacher) {
//    JavaTeacher javaTeacher = (JavaTeacher) teacher; //downcasting
//    javaTeacher.teach(); //teaches advanced java
//    javaTeacher.teachJava(); //teaches java basics
//} else {
//    System.out.println("teacher is not a JavaTeacher");
//}





