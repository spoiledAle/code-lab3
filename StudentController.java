public class StudentController {

    public Student createStudent(Student student) {
        Student savedStudent = studentService.createStudent(student);
        return savedStudent;
    }

}
