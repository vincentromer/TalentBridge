package se.iths.talentbridge.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import se.iths.talentbridge.model.Internship;

public interface InternshipRepository extends MongoRepository<Internship, String> {

}
