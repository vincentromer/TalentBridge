package se.iths.talentbridge.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;
import org.springframework.dao.DataIntegrityViolationException;
import se.iths.talentbridge.model.Student;

import java.util.Optional;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

//Testerna för StudentRepository och MongoDB
@DataMongoTest
public class StudentRepositoryTest {

    //Kopplingen mellan StudentRepository och Spring
    @Autowired
    private StudentRepository studentRepository;

    //Rensar collectionen i testdatabasen före varje test
    @BeforeEach
    void setUp() {
        studentRepository.deleteAll();

    }

    //Testar om en student kan sparas och hämtas från databasen
    @Test
    void shouldSaveAndFindStudent() {

        //Arrange
        Student student = new Student("Woody");
        student.setEmail("woody@test.com");
        student.setEducation("Java Developer");
        student.setSkills(List.of("Java", "MongoDB"));
        student.setLocation("Stockholm");

        //Act
        Student savedStudent = studentRepository.save(student);

        Optional<Student> foundStudent =
                studentRepository.findById(savedStudent.getId());

        //Assert
        assertTrue(foundStudent.isPresent());

        Student retrievedStudent = foundStudent.get();

        assertEquals("Woody", retrievedStudent.getName());
        assertEquals("woody@test.com", retrievedStudent.getEmail());
        assertEquals("Java Developer", retrievedStudent.getEducation());
        assertEquals(List.of("Java", "MongoDB"), retrievedStudent.getSkills());
        assertEquals("Stockholm", retrievedStudent.getLocation());

    }

    //Test för namn på student som nekas
    @Test
    void shouldRejectStudentWithoutName() {
        Student student = new Student(null);

        assertThrows(DataIntegrityViolationException.class, () -> {
            studentRepository.save(student);
        });
    }
}