package se.iths.talentbridge.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import se.iths.talentbridge.model.Student;

public interface StudentRepository extends MongoRepository<Student, String> {
}