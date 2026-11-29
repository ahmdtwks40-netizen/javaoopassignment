public class Main {
    public static void main(String[] args) {

        Person person = new Person("Ahmed", "P001");
        Student student = new Student("Ali", "S001");
        Lecturer lecturer = new Lecturer("Omar", "L001");

        person.introduce();
        student.introduce();
        lecturer.introduce();
    }
}
