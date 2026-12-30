package se.iths.talentbridge;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.iths.talentbridge.model.Company;
import se.iths.talentbridge.model.Internship;
import se.iths.talentbridge.model.Student;
import se.iths.talentbridge.repository.CompanyRepository;
import se.iths.talentbridge.repository.InternshipRepository;
import se.iths.talentbridge.repository.StudentRepository;

import java.util.List;

@SpringBootApplication
public class TalentBridgeApplication implements CommandLineRunner {

    private final CompanyRepository companyRepository;
    private final InternshipRepository internshipRepository;
    private final StudentRepository studentRepository;

    public TalentBridgeApplication(CompanyRepository companyRepository, InternshipRepository internshipRepository, StudentRepository studentRepository) {
        this.companyRepository = companyRepository;
        this.internshipRepository = internshipRepository;
        this.studentRepository = studentRepository;
    }


    @Value("${app.run.enabled:true}")
    private boolean runEnabled;


    public static void main(String[] args) {
        SpringApplication.run(TalentBridgeApplication.class, args);
    }

    @Override
    public void run(String... args) {
        if (!runEnabled) {
            return;
        }
        //Company
        Company company = new Company("Exempelföretag AB");
        company.setLocation("Stockholm");
        company.setIndustry("IT");
        company.setAcceptsInterns(true);

        companyRepository.save(company);

        List<Company> companyList = companyRepository.findAll();

        for (Company company1 : companyList) {
            IO.println(company1);
        }

        //Internship
        Internship internship1 = new Internship("Java Developer Intern");
        internship1.setCompanyName("Exempelföretag AB");
        internship1.setLocation("Stockholm");
        internship1.setOpen(true);

        internshipRepository.save(internship1);

        List<Internship> internships = internshipRepository.findAll();

        for (Internship internship : internships) {
            IO.println(internship);
        }

        //Student
        Student student = new Student("Test Student");
        student.setEmail("test@student.com");
        student.setEducation("Java Developer");
        student.setSkills(List.of("Java", "MongoDB"));
        student.setLocation("Stockholm");

        studentRepository.save(student);

        List<Student> students = studentRepository.findAll();

        for (Student student1 : students) {
            IO.println(student1);
        }
    }
}
