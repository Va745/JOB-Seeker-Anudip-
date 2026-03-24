package jobseekear;

public class Interview {

	    public static final String[] MODES = {"Online", "Offline", "Phone"};

	    private int id;
	    private int applicationId;
	    private String interviewDate;
	    private String interviewTime;
	    private String mode;
	    private String interviewerName;
	    private String notes;
	    private String result;  // Pending, Passed, Failed

	    // For display
	    private String companyName;
	    private String jobTitle;

	    public Interview() {}

	    public Interview(int id, int applicationId, String interviewDate,
	                     String interviewTime, String mode, String interviewerName,
	                     String notes, String result) {
	        this.id = id;
	        this.applicationId = applicationId;
	        this.interviewDate = interviewDate;
	        this.interviewTime = interviewTime;
	        this.mode = mode;
	        this.interviewerName = interviewerName;
	        this.notes = notes;
	        this.result = result;
	    }

	    // ── Getters & Setters ──────────────────────────────
	    public int getId()                              { return id; }
	    public void setId(int id)                       { this.id = id; }

	    public int getApplicationId()                   { return applicationId; }
	    public void setApplicationId(int a)             { this.applicationId = a; }

	    public String getInterviewDate()                { return interviewDate; }
	    public void setInterviewDate(String d)          { this.interviewDate = d; }

	    public String getInterviewTime()                { return interviewTime; }
	    public void setInterviewTime(String t)          { this.interviewTime = t; }

	    public String getMode()                         { return mode; }
	    public void setMode(String m)                   { this.mode = m; }

	    public String getInterviewerName()              { return interviewerName; }
	    public void setInterviewerName(String n)        { this.interviewerName = n; }

	    public String getNotes()                        { return notes; }
	    public void setNotes(String n)                  { this.notes = n; }

	    public String getResult()                       { return result; }
	    public void setResult(String r)                 { this.result = r; }

	    public String getCompanyName()                  { return companyName; }
	    public void setCompanyName(String c)            { this.companyName = c; }

	    public String getJobTitle()                     { return jobTitle; }
	    public void setJobTitle(String t)               { this.jobTitle = t; }

	    @Override
	    public String toString() {
	        return String.format(
	            "  [Int #%d] App#%d | %-15s | %s at %s | Mode: %-8s | Result: %s",
	            id, applicationId,
	            companyName != null ? companyName : "Company",
	            interviewDate, interviewTime, mode, result
	        );
	    }
	}