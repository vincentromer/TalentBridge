package se.iths.talentbridge.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import se.iths.talentbridge.model.Student;

@Repository
public interface StudentRepository extends MongoRepository<Student, String> {
}