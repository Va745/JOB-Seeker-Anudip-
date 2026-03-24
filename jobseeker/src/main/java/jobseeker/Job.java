package jobseekear;

	/**
	 * Model class representing a Job listing.
	 */
	public class Job {
	    private int id;
	    private String companyName;
	    private String jobTitle;
	    private String location;
	    private String salaryRange;
	    private String jobType;
	    private String description;
	    private String postedDate;

	    public Job() {}

	    public Job(int id, String companyName, String jobTitle, String location,
	               String salaryRange, String jobType, String description, String postedDate) {
	        this.id = id;
	        this.companyName = companyName;
	        this.jobTitle = jobTitle;
	        this.location = location;
	        this.salaryRange = salaryRange;
	        this.jobType = jobType;
	        this.description = description;
	        this.postedDate = postedDate;
	    }

	    // ── Getters & Setters ──────────────────────────────
	    public int getId()                          { return id; }
	    public void setId(int id)                   { this.id = id; }

	    public String getCompanyName()              { return companyName; }
	    public void setCompanyName(String c)        { this.companyName = c; }

	    public String getJobTitle()                 { return jobTitle; }
	    public void setJobTitle(String t)           { this.jobTitle = t; }

	    public String getLocation()                 { return location; }
	    public void setLocation(String l)           { this.location = l; }

	    public String getSalaryRange()              { return salaryRange; }
	    public void setSalaryRange(String s)        { this.salaryRange = s; }

	    public String getJobType()                  { return jobType; }
	    public void setJobType(String t)            { this.jobType = t; }

	    public String getDescription()              { return description; }
	    public void setDescription(String d)        { this.description = d; }

	    public String getPostedDate()               { return postedDate; }
	    public void setPostedDate(String p)         { this.postedDate = p; }

	    @Override
	    public String toString() {
	        return String.format(
	            "  [%d] %-20s | %-25s | %-15s | %-12s | %s",
	            id, companyName, jobTitle, location, jobType, salaryRange
	        );
	    }

}
