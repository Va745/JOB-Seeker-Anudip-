package jobseekear;

	/**
	 * Model class representing the Applicant (You).
	 */
	public class Applicant {
	    private int id;
	    private String name;
	    private String email;
	    private String phone;
	    private String[] skills;     // Array usage
	    private String resumeSummary;

	    public Applicant() {}

	    public Applicant(int id, String name, String email, String phone,
	                     String[] skills, String resumeSummary) {
	        this.id = id;
	        this.name = name;
	        this.email = email;
	        this.phone = phone;
	        this.skills = skills;
	        this.resumeSummary = resumeSummary;
	    }

	    // ── Getters & Setters ──────────────────────────────
	    public int getId()                  { return id; }
	    public void setId(int id)           { this.id = id; }

	    public String getName()             { return name; }
	    public void setName(String name)    { this.name = name; }

	    public String getEmail()            { return email; }
	    public void setEmail(String email)  { this.email = email; }

	    public String getPhone()            { return phone; }
	    public void setPhone(String phone)  { this.phone = phone; }

	    public String[] getSkills()         { return skills; }
	    public void setSkills(String[] s)   { this.skills = s; }

	    public String getSkillsAsString() {
	        if (skills == null || skills.length == 0) return "N/A";
	        return String.join(", ", skills);
	    }

	    public String getResumeSummary()              { return resumeSummary; }
	    public void setResumeSummary(String summary)  { this.resumeSummary = summary; }

	    @Override
	    public String toString() {
	        return String.format(
	            "\n  ╔══════════════════════ MY PROFILE ══════════════════════╗" +
	            "\n  ║  ID       : %-40d║" +
	            "\n  ║  Name     : %-40s║" +
	            "\n  ║  Email    : %-40s║" +
	            "\n  ║  Phone    : %-40s║" +
	            "\n  ║  Skills   : %-40s║" +
	            "\n  ║  Summary  : %-40s║" +
	            "\n  ╚═════════════════════════════════════════════════════════╝",
	            id, name, email, phone, getSkillsAsString(), resumeSummary
	        );
	    }
	}
