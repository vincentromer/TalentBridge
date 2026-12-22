package se.iths.talentbridge.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import se.iths.talentbridge.model.Company;

@Repository
public interface CompanyRepository extends MongoRepository<Company, String> {
}
