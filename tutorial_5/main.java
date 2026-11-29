public class main {
    public static void main(String[] args) {

        Student student = new Student(
            "202509010403",
            "Ahmed",
            3.5,
            "Information Technology"
        );

        System.out.println("STUDENT INFORMATION");
        System.out.println("-------------------");
        System.out.println("Student ID: " + student.getStudentID());
        System.out.println("Name: " + student.getName());
        System.out.println("CGPA: " + student.getCgpa());
        System.out.println("Programme: " + student.getProgramme());
    }
}
