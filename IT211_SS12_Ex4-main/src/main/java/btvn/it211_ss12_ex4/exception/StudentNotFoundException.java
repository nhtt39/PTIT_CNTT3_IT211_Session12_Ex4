package btvn.it211_ss12_ex4.exception;

public class StudentNotFoundException extends RuntimeException {

    public StudentNotFoundException(Long id) {
        super("Không tìm thấy Student với id: " + id);
    }
}
