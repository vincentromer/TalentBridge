package se.iths.talentbridge;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.iths.talentbridge.model.Company;
import se.iths.talentbridge.repository.CompanyRepository;

import java.util.List;

@SpringBootApplication
public class TalentBridgeApplication implements CommandLineRunner {

	private final CompanyRepository companyRepository;

	public TalentBridgeApplication(CompanyRepository companyRepository) {
		this.companyRepository = companyRepository;
	}

	@Value("${app.run.enabled:true}")
	private boolean runEnabled;

	public static void main(String[] args) {
		SpringApplication.run(TalentBridgeApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		if (!runEnabled) {
			return;
		}

		Company company = new Company("Exempelföretag AB");
		company.setLocation("Stockholm");
		company.setIndustry("IT");
		company.setAcceptsInterns(true);

		companyRepository.save(company);
		
		List<Company> companyList = companyRepository.findAll();

		for (Company company1 : companyList) {
			IO.println(company1);
		}
	}

}
