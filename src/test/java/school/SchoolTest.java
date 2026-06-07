package school;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SchoolTest {

    @Test
    void constructorShouldStoreSchoolName() {

        School school = new School("Code Academy");

        assertEquals(
                "Code Academy",
                school.getSchoolName(),
                "Constructor should store the school name."
        );
    }

    @Test
    void schoolShouldStartWithNoCourses() {

        School school = new School("Code Academy");

        assertEquals(
                0,
                school.getCourseCount(),
                "A newly created school should contain no courses."
        );
    }

    @Test
    void addingCourseShouldIncreaseCourseCount() {

        School school = new School("Code Academy");

        Course course = new Course("Java Fundamentals");

        school.addCourse(course);

        assertEquals(
                1,
                school.getCourseCount(),
                "Adding a course should increase the course count."
        );
    }

    @Test
    void addedCourseShouldExistInSchool() {

        School school = new School("Code Academy");

        Course course = new Course("Java Fundamentals");

        school.addCourse(course);

        assertTrue(
                school.hasCourse("Java Fundamentals"),
                "School should report that an added course exists."
        );
    }

    @Test
    void schoolShouldReturnAllCourses() {

        School school = new School("Code Academy");

        school.addCourse(new Course("Java"));
        school.addCourse(new Course("Python"));

        List<Course> courses = school.getCourses();

        assertEquals(
                2,
                courses.size(),
                "getCourses should return all courses."
        );
    }

    @Test
    void duplicateCoursesShouldNotBeAllowed() {

        School school = new School("Code Academy");

        school.addCourse(new Course("Java"));

        Exception exception = assertThrows(
                IllegalArgumentException.class,
                () -> school.addCourse(new Course("Java")),
                "A school should not contain duplicate course names."
        );

        assertEquals(
                "Course already exists",
                exception.getMessage(),
                "Exception message should explain why adding failed."
        );
    }

    @Test
    void removingCourseShouldDecreaseCourseCount() {

        School school = new School("Code Academy");

        school.addCourse(new Course("Java"));

        school.removeCourse("Java");

        assertEquals(
                0,
                school.getCourseCount(),
                "Removing a course should decrease the course count."
        );
    }

    @Test
    void removingUnknownCourseShouldThrowException() {

        School school = new School("Code Academy");

        Exception exception = assertThrows(
                IllegalArgumentException.class,
                () -> school.removeCourse("Unknown"),
                "Removing a course that does not exist should fail."
        );

        assertEquals(
                "Course not found",
                exception.getMessage(),
                "Exception message should explain why removal failed."
        );
    }

    @Test
    void schoolCanSearchForStudentAcrossCourses() {

        School school = new School("Code Academy");

        Course java = new Course("Java Fundamentals");

        Student student = new Student(
                "John",
                20,
                "ST001"
        );

        java.addStudent(student);

        school.addCourse(java);

        assertTrue(
                school.hasStudent("ST001"),
                "School should be able to locate a student across all courses."
        );
    }

    @Test
    void schoolShouldReturnTotalStudentCount() {

        School school = new School("Code Academy");

        Course java = new Course("Java");

        java.addStudent(
                new Student(
                        "John",
                        20,
                        "ST001"
                )
        );

        java.addStudent(
                new Student(
                        "Peter",
                        22,
                        "ST002"
                )
        );

        school.addCourse(java);

        assertEquals(
                2,
                school.getTotalStudentCount(),
                "School should calculate the total number of enrolled students."
        );
    }

    @Test
    void schoolNameCannotBeBlank() {

        Exception exception = assertThrows(
                IllegalArgumentException.class,
                () -> new School(""),
                "A school must have a valid name."
        );

        assertEquals(
                "School name cannot be blank",
                exception.getMessage(),
                "Exception message should explain the validation failure."
        );
    }

    @Test
    void toStringShouldContainSchoolName() {

        School school = new School("Code Academy");

        String result = school.toString();

        assertTrue(
                result.contains("Code Academy"),
                "toString should include the school name."
        );
    }

    @Test
    void twoSchoolsWithSameNameShouldBeEqual() {

        School first = new School("Code Academy");
        School second = new School("Code Academy");

        assertEquals(
                first,
                second,
                "Schools with the same name should be equal."
        );
    }

    @Test
    void schoolShouldSupportMultipleCoursesWithStudents() {

        School school = new School("Code Academy");

        Course java = new Course("Java");
        Course python = new Course("Python");

        java.addStudent(
                new Student(
                        "John",
                        20,
                        "ST001"
                )
        );

        python.addStudent(
                new Student(
                        "Sarah",
                        21,
                        "ST002"
                )
        );

        school.addCourse(java);
        school.addCourse(python);

        assertEquals(
                2,
                school.getCourseCount(),
                "School should manage multiple courses."
        );

        assertEquals(
                2,
                school.getTotalStudentCount(),
                "School should correctly count students across multiple courses."
        );
    }
}