package school;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PersonTest {

    @Test
    void personShouldBeAbstract() {

        assertTrue(Person.class.isAssignableFrom(Person.class),
                "Person class must exist.");

        assertTrue(java.lang.reflect.Modifier.isAbstract(Person.class.getModifiers()),
                "Person must be declared as an abstract class.");
    }

    @Test
    void constructorShouldInitializeNameAndAge() {

        Student student = new Student("John", 20);

        assertEquals("John", student.getName(),
                "Constructor should store the provided name.");

        assertEquals(20, student.getAge(),
                "Constructor should store the provided age.");
    }

    @Test
    void nameCanBeUpdatedUsingSetter() {

        Student student = new Student("John", 20);

        student.setName("Peter");

        assertEquals("Peter", student.getName(),
                "setName should update the name field.");
    }

    @Test
    void ageCanBeUpdatedUsingSetter() {

        Student student = new Student("John", 20);

        student.setAge(25);

        assertEquals(25, student.getAge(),
                "setAge should update the age field.");
    }

    @Test
    void toStringShouldContainNameAndAge() {

        Student student = new Student("John", 20);

        String result = student.toString();

        assertTrue(result.contains("John"),
                "toString should include the person's name.");

        assertTrue(result.contains("20"),
                "toString should include the person's age.");
    }

    @Test
    void getRoleMustBeImplementedBySubclasses() {

        Student student = new Student("John", 20);

        assertEquals("Student", student.getRole(),
                "Student must implement getRole().");
    }

    @Test
    void personReferenceShouldSupportPolymorphism() {

        Person person = new Student("John", 20);

        assertEquals("Student", person.getRole(),
                "A Person reference should call the Student implementation of getRole().");
    }

    @Test
    void ageCannotBeNegative() {

        Exception exception = assertThrows(
                IllegalArgumentException.class,
                () -> new Student("John", -1),
                "Creating a person with a negative age should throw an exception."
        );

        assertEquals("Age cannot be negative", exception.getMessage(),
                "Exception message must explain why creation failed.");
    }
}