package school;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TeacherTest {

    @Test
    void teacherMustInheritFromPerson() {

        Teacher teacher = new Teacher(
                "Sarah",
                35,
                "Mathematics"
        );

        assertTrue(
                teacher instanceof Person,
                "Teacher must inherit from Person."
        );
    }

    @Test
    void constructorShouldStoreSubject() {

        Teacher teacher = new Teacher(
                "Sarah",
                35,
                "Mathematics"
        );

        assertEquals(
                "Mathematics",
                teacher.getSubject(),
                "Constructor should store the subject."
        );
    }

    @Test
    void subjectCanBeUpdated() {

        Teacher teacher = new Teacher(
                "Sarah",
                35,
                "Mathematics"
        );

        teacher.setSubject("Science");

        assertEquals(
                "Science",
                teacher.getSubject(),
                "setSubject should update the subject."
        );
    }

    @Test
    void getRoleShouldReturnTeacher() {

        Teacher teacher = new Teacher(
                "Sarah",
                35,
                "Mathematics"
        );

        assertEquals(
                "Teacher",
                teacher.getRole(),
                "Teacher implementation of getRole should return Teacher."
        );
    }

    @Test
    void toStringShouldContainSubject() {

        Teacher teacher = new Teacher(
                "Sarah",
                35,
                "Mathematics"
        );

        String result = teacher.toString();

        assertTrue(
                result.contains("Mathematics"),
                "toString should include the teacher's subject."
        );
    }

    @Test
    void twoTeachersWithSameDataShouldBeEqual() {

        Teacher first = new Teacher(
                "Sarah",
                35,
                "Mathematics"
        );

        Teacher second = new Teacher(
                "Sarah",
                35,
                "Mathematics"
        );

        assertEquals(
                first,
                second,
                "Teachers with identical data should be equal."
        );
    }

    @Test
    void subjectCannotBeBlank() {

        Exception exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Teacher(
                        "Sarah",
                        35,
                        ""
                ),
                "A teacher must have a valid subject."
        );

        assertEquals(
                "Subject cannot be blank",
                exception.getMessage(),
                "Exception message should explain the validation failure."
        );
    }

    @Test
    void personReferenceShouldUseTeacherBehavior() {

        Person person = new Teacher(
                "Sarah",
                35,
                "Mathematics"
        );

        assertEquals(
                "Teacher",
                person.getRole(),
                "Polymorphism should call the Teacher implementation."
        );
    }

    @Test
    void studentAndTeacherShouldHaveDifferentRoles() {

        Student student = new Student(
                "John",
                20,
                "ST001"
        );

        Teacher teacher = new Teacher(
                "Sarah",
                35,
                "Mathematics"
        );

        assertNotEquals(
                student.getRole(),
                teacher.getRole(),
                "Different subclasses should provide different role values."
        );
    }
}