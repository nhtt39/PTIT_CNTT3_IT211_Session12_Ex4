package btvn.it211_ss12_ex4.service;

import btvn.it211_ss12_ex4.exception.StudentNotFoundException;
import btvn.it211_ss12_ex4.model.Student;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    private static final Logger logger = LoggerFactory.getLogger(StudentService.class);

    private final List<Student> students = new ArrayList<>();
    private Long currentId = 1L;

    public StudentService() {
        students.add(new Student(currentId++, "SV001", "Nguyen Van A", "Java Backend", 3.5));
        students.add(new Student(currentId++, "SV002", "Tran Thi B", "Frontend", 3.7));
    }

    public List<Student> getAllStudents() {
        return students;
    }

    public Student getStudentById(Long id) {
        return students.stream()
                .filter(student -> student.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> {
                    logger.warn("StudentNotFoundException bị ném với id: {}", id);
                    return new StudentNotFoundException(id);
                });
    }

    public Student addStudent(Student student) {
        student.setId(currentId++);
        students.add(student);
        logger.info("Thêm mới Student thành công: id={}, fullName={}", student.getId(), student.getFullName());
        return student;
    }

    public Student updateStudent(Long id, Student newStudent) {
        Student existingStudent = getStudentById(id);

        existingStudent.setStudentCode(newStudent.getStudentCode());
        existingStudent.setFullName(newStudent.getFullName());
        existingStudent.setMajor(newStudent.getMajor());
        existingStudent.setGpa(newStudent.getGpa());

        logger.info("Cập nhật Student thành công: id={}, fullName={}", existingStudent.getId(), existingStudent.getFullName());

        return existingStudent;
    }

    public void deleteStudent(Long id) {
        Student student = getStudentById(id);
        students.remove(student);
        logger.info("Xóa Student thành công với id: {}", id);
    }
}
