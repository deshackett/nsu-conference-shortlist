package Conference;

public class Conference {
    private String name;
    private String dates;
    private String company;
    private String person;
    private String schoolConflict;

    public Conference(String name, String dates, String company,
                      String person, String schoolConflict) {
        this.name = name;
        this.dates = dates;
        this.company = company;
        this.person = person;
        this.schoolConflict = schoolConflict;
    }

    public String getName() {
        return name;
    }

    public String getDates() {
        return dates;
    }

    public String getCompany() {
        return company;
    }

    public String getPerson() {
        return person;
    }

    public String getSchoolConflict() {
        return schoolConflict;
    }
}