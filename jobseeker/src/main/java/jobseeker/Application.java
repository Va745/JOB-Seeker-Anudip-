package jobseekear;

	/**
	 * Model class representing a Job Application.
	 * Valid statuses: Applied, Shortlisted, Interview, Offered, Rejected
	 */
	public class Application {

	    // Status constants (String array usage)
	    public static final String[] VALID_STATUSES = {
	        "Applied", "Shortlisted", "Interview", "Offered", "Rejected"
	    };

	    private int id;
	    private int applicantId;
	    private int jobId;
	    private String status;
	    private String appliedDate;
	    private String notes;

	    // For display purposes (joined from other tables)
	    private String companyName;
	    private String jobTitle;

	    public Application() {}

	    public Application(int id, int applicantId, int jobId,
	                       String status, String appliedDate, String notes) {
	        this.id = id;
	        this.applicantId = applicantId;
	        this.jobId = jobId;
	        this.status = status;
	        this.appliedDate = appliedDate;
	        this.notes = notes;
	    }

	    public static boolean isValidStatus(String status) {
	        for (String s : VALID_STATUSES) {
	            if (s.equalsIgnoreCase(status)) return true;
	        }
	        return false;
	    }

	    // ── Getters & Setters ──────────────────────────────
	    public int getId()                          { return id; }
	    public void setId(int id)                   { this.id = id; }

	    public int getApplicantId()                 { return applicantId; }
	    public void setApplicantId(int a)           { this.applicantId = a; }

	    public int getJobId()                       { return jobId; }
	    public void setJobId(int j)                 { this.jobId = j; }

	    public String getStatus()                   { return status; }
	    public void setStatus(String s)             { this.status = s; }

	    public String getAppliedDate()              { return appliedDate; }
	    public void setAppliedDate(String d)        { this.appliedDate = d; }

	    public String getNotes()                    { return notes; }
	    public void setNotes(String n)              { this.notes = n; }

	    public String getCompanyName()              { return companyName; }
	    public void setCompanyName(String c)        { this.companyName = c; }

	    public String getJobTitle()                 { return jobTitle; }
	    public void setJobTitle(String t)           { this.jobTitle = t; }

	    @Override
	    public String toString() {
	        return String.format(
	            "  [App #%d] %-20s | %-25s | Status: %-12s | Applied: %s",
	            id,
	            companyName != null ? companyName : "Job #" + jobId,
	            jobTitle != null ? jobTitle : "-",
	            status,
	            appliedDate
	        );
	    }
	

}
