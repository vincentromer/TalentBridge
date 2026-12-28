package se.iths.talentbridge;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.iths.talentbridge.model.Internship;
import se.iths.talentbridge.repository.InternshipRepository;

import java.util.List;

@SpringBootApplication
public class TalentBridgeApplication implements CommandLineRunner {

	@Value("${app.run.enabled:true}")
	private boolean runEnabled;
	@Autowired
	private InternshipRepository internshipRepository;

	public static void main(String[] args) {
		SpringApplication.run(TalentBridgeApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception{
		if (!runEnabled) {
			return;
		}

		Internship internship1 = new Internship("Java Developer Intern");
		internship1.setCompanyName("Nordic Tech AB");
		internship1.setLocation("Stockholm");
		internship1.setOpen(true);
		internshipRepository.save(internship1);

		List<Internship> internships = internshipRepository.findAll();
		for(Internship internship : internships){
			System.out.println(internship);
		}
	}

}
