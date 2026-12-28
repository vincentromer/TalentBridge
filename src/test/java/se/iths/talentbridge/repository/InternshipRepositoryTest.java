package se.iths.talentbridge.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;
import org.springframework.dao.DataIntegrityViolationException;
import se.iths.talentbridge.model.Internship;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataMongoTest
public class InternshipRepositoryTest {

    @Autowired
    private InternshipRepository internshipRepository;

    // Rensar collectionen i testdatabasen före varje test.
    @BeforeEach
    void resetTestData() {
        internshipRepository.deleteAll();
    }

    // Kontrollerar att en giltig LIA-plats kan sparas och hämtas.
    @Test
    void saveAndFindInternship() {

        // Arrange
        Internship internship = new Internship("Java Developer");

        internship.setCompanyName("Test Company");
        internship.setLocation("Stockholm");
        internship.setOpen(true);

        // Act
        Internship savedInternship = internshipRepository.save(internship);

        Optional<Internship> foundInternship =
                internshipRepository.findById(savedInternship.getId());

        // Assert
        assertTrue(foundInternship.isPresent());

        Internship retrievedInternship = foundInternship.get();

        // Kontrollerar att de hämtade värdena är korrekta.
        assertEquals(internship.getTitle(), retrievedInternship.getTitle());
        assertEquals(internship.getCompanyName(), retrievedInternship.getCompanyName());
        assertEquals(internship.getLocation(), retrievedInternship.getLocation());
        assertEquals(internship.getOpen(), retrievedInternship.getOpen());
    }

    // Kontrollerar att MongoDB avvisar en LIA-plats utan titel.
    @Test
    void shouldRejectInternshipWithoutTitle() {

        // Arrange
        Internship internship = new Internship(null);

        // Act & Assert
        assertThrows(DataIntegrityViolationException.class,
                () -> internshipRepository.save(internship));
    }
}