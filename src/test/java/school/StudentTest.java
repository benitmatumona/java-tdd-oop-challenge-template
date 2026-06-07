package school;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StudentTest {

    @Test
    void studentMustInheritFromPerson() {

        Student student = new Student("John", 20);

        assertTrue(student instanceof Person,
                "Student must inherit from Person.");
    }

    @Test
    void studentShouldStoreStudentNumber() {

        Student student = new Student(
                "John",
                20,
                "ST001"
        );

        assertEquals(
                "ST001",
                student.getStudentNumber(),
                "Constructor should store the student number."
        );
    }

    @Test
    void studentNumberCanBeUpdated() {

        Student student = new Student(
                "John",
                20,
                "ST001"
        );

        student.setStudentNumber("ST002");

        assertEquals(
                "ST002",
                student.getStudentNumber(),
                "setStudentNumber should update the student number."
        );
    }

    @Test
    void getRoleShouldReturnStudent() {

        Student student = new Student(
                "John",
                20,
                "ST001"
        );

        assertEquals(
                "Student",
                student.getRole(),
                "Student implementation of getRole should return Student."
        );
    }

    @Test
    void toStringShouldContainStudentNumber() {

        Student student = new Student(
                "John",
                20,
                "ST001"
        );

        String result = student.toString();

        assertTrue(
                result.contains("ST001"),
                "toString should include the student number."
        );
    }

    @Test
    void twoStudentsWithSameDataShouldBeEqual() {

        Student first = new Student(
                "John",
                20,
                "ST001"
        );

        Student second = new Student(
                "John",
                20,
                "ST001"
        );

        assertEquals(
                first,
                second,
                "Students with identical data should be equal."
        );
    }

    @Test
    void studentNumberCannotBeBlank() {

        Exception exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Student(
                        "John",
                        20,
                        ""
                ),
                "A blank student number should not be accepted."
        );

        assertEquals(
                "Student number cannot be blank",
                exception.getMessage(),
                "Exception message should explain the validation failure."
        );
    }

    @Test
    void personReferenceShouldUseStudentBehavior() {

        Person person = new Student(
                "John",
                20,
                "ST001"
        );

        assertEquals(
                "Student",
                person.getRole(),
                "Polymorphism should call the Student implementation."
        );
    }
}