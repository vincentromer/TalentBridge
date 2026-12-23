package se.iths.talentbridge.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "companies")
public class Company {

    @Id
    private String id;

    private String name;
    private String location;
    private String industry;
    private Boolean acceptsInterns;

    public Company(String name) {
        this.name = name;
    }

    protected Company() {}

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public String getIndustry() {
        return industry;
    }

    public Boolean getAcceptsInterns() {
        return acceptsInterns;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setIndustry(String industry) {
        this.industry = industry;
    }

    public void setAcceptsInterns(Boolean acceptsInterns) {
        this.acceptsInterns = acceptsInterns;
    }

    @Override
    public String toString() {
        return "Company{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", location='" + location + '\'' +
                ", industry='" + industry + '\'' +
                ", acceptsInterns=" + acceptsInterns +
                '}';
    }
}
