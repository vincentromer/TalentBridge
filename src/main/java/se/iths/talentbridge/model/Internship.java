package se.iths.talentbridge.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "internships")
public class Internship {
    @Id
    private String id;
    private String title;
    private String companyName;
    private String location;
    private Boolean open;

    public Internship(String title, String companyName, String location, Boolean open) {
        this.title = title;
        this.companyName = companyName;
        this.location = location;
        this.open = open;
    }

    //region Getters

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getLocation() {
        return location;
    }

    public Boolean getOpen() {
        return open;
    }

    //endregion


    @Override
    public String toString() {
        return "Internship{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", companyName='" + companyName + '\'' +
                ", location='" + location + '\'' +
                ", open=" + open +
                '}';
    }
}
