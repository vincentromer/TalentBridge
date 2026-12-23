package se.iths.talentbridge.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;
import org.springframework.dao.DataIntegrityViolationException;
import se.iths.talentbridge.model.Company;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataMongoTest
public class CompanyRepositoryTest {
    @Autowired
    private CompanyRepository companyRepository;

    @BeforeEach
    public void deleteAll() {
        companyRepository.deleteAll();
    }

    @Test
    void testFindByIdReturnsSavedCompanyFields() {
        // Arrange
        Company company = new Company("Test Company");
        company.setLocation("Test");
        company.setIndustry("Testing");
        company.setAcceptsInterns(true);

        // Act
        companyRepository.save(company);
        Optional<Company> optionalCompany = companyRepository.findById(company.getId());

        // Assert
        assertTrue(optionalCompany.isPresent());
        Company retrievedCompany = optionalCompany.get();
        assertEquals(company.getName(), retrievedCompany.getName());
        assertEquals(company.getLocation(), retrievedCompany.getLocation());
        assertEquals(company.getIndustry(), retrievedCompany.getIndustry());
        assertEquals(company.getAcceptsInterns(), retrievedCompany.getAcceptsInterns());
    }

    @Test
    void testSaveRejectsCompanyWithNullName() {
        // Arrange
        Company company = new Company(null);

        // Act & Assert
        assertThrows(DataIntegrityViolationException.class, () -> companyRepository.save(company));
    }


}
