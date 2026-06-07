package school;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CourseTest {

    @Test
    void constructorShouldStoreCourseName() {

        Course course = new Course("Java Fundamentals");

        assertEquals(
                "Java Fundamentals",
                course.getCourseName(),
                "Constructor should store the course name."
        );
    }

    @Test
    void courseNameCanBeUpdated() {

        Course course = new Course("Java Fundamentals");

        course.setCourseName("Advanced Java");

        assertEquals(
                "Advanced Java",
                course.getCourseName(),
                "setCourseName should update the course name."
        );
    }

    @Test
    void courseShouldStartWithNoStudents() {

        Course course = new Course("Java Fundamentals");

        assertEquals(
                0,
                course.getStudentCount(),
                "A newly created course should contain no students."
        );
    }

    @Test
    void addStudentShouldIncreaseStudentCount() {

        Course course = new Course("Java Fundamentals");

        Student student = new Student(
                "John",
                20,
                "ST001"
        );

        course.addStudent(student);

        assertEquals(
                1,
                course.getStudentCount(),
                "Adding a student should increase the student count."
        );
    }

    @Test
    void addedStudentShouldExistInCourse() {

        Course course = new Course("Java Fundamentals");

        Student student = new Student(
                "John",
                20,
                "ST001"
        );

        course.addStudent(student);

        assertTrue(
                course.hasStudent("ST001"),
                "Course should report that the added student exists."
        );
    }

    @Test
    void courseShouldReturnListOfStudents() {

        Course course = new Course("Java Fundamentals");

        Student student = new Student(
                "John",
                20,
                "ST001"
        );

        course.addStudent(student);

        List<Student> students = course.getStudents();

        assertEquals(
                1,
                students.size(),
                "getStudents should return all enrolled students."
        );
    }

    @Test
    void removeStudentShouldDecreaseCount() {

        Course course = new Course("Java Fundamentals");

        Student student = new Student(
                "John",
                20,
                "ST001"
        );

        course.addStudent(student);

        course.removeStudent("ST001");

        assertEquals(
                0,
                course.getStudentCount(),
                "Removing a student should decrease the student count."
        );
    }

    @Test
    void removingUnknownStudentShouldThrowException() {

        Course course = new Course("Java Fundamentals");

        Exception exception = assertThrows(
                IllegalArgumentException.class,
                () -> course.removeStudent("UNKNOWN"),
                "Removing a student that does not exist should fail."
        );

        assertEquals(
                "Student not found",
                exception.getMessage(),
                "Exception message should explain why removal failed."
        );
    }

    @Test
    void duplicateStudentNumbersShouldNotBeAllowed() {

        Course course = new Course("Java Fundamentals");

        Student first = new Student(
                "John",
                20,
                "ST001"
        );

        Student second = new Student(
                "Peter",
                22,
                "ST001"
        );

        course.addStudent(first);

        Exception exception = assertThrows(
                IllegalArgumentException.class,
                () -> course.addStudent(second),
                "Two students with the same student number should not be allowed."
        );

        assertEquals(
                "Student already enrolled",
                exception.getMessage(),
                "Exception message should explain why enrollment failed."
        );
    }

    @Test
    void courseNameCannotBeBlank() {

        Exception exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Course(""),
                "A course must have a name."
        );

        assertEquals(
                "Course name cannot be blank",
                exception.getMessage(),
                "Exception message should explain the validation failure."
        );
    }

    @Test
    void toStringShouldContainCourseName() {

        Course course = new Course("Java Fundamentals");

        String result = course.toString();

        assertTrue(
                result.contains("Java Fundamentals"),
                "toString should include the course name."
        );
    }

    @Test
    void twoCoursesWithSameNameShouldBeEqual() {

        Course first = new Course("Java Fundamentals");
        Course second = new Course("Java Fundamentals");

        assertEquals(
                first,
                second,
                "Courses with the same name should be equal."
        );
    }
}