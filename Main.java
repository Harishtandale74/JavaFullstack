public class Main {
    public static void main(String[] args) {
    
        Teacher teacher = new JavaTeacher();
        Teacher teacher1=new Teacher();
        Teacher teacher2 = new AptitudeTeacher();
        Teacher teacher3 = new TestingTrainerTeacher();
        teacher.teach();
        teacher.teach();
        teacher2.teach();
        teacher3.teach();

    }
}