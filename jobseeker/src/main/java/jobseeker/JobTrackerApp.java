package jobseekear;

	import java.time.LocalDate;
	import java.util.Arrays;
	import java.util.InputMismatchException;
	import java.util.List;
	import java.util.Scanner;

	/**
	 * ╔══════════════════════════════════════════════════════════╗
	 *  JOB APPLICATION TRACKER - Console Application
	 *  Tech Stack: Java | MySQL | JDBC | Arrays | Strings
	 *              Exception Handling | CRUD Operations
	 * ╚══════════════════════════════════════════════════════════╝
	 */
	public class JobTrackerApp {

	    static Scanner sc = new Scanner(System.in);
	    static ApplicantDAO applicantDAO   = new ApplicantDAO();
	    static JobDAO       jobDAO         = new JobDAO();
	    static ApplicationDAO appDAO      = new ApplicationDAO();
	    static InterviewDAO   interviewDAO = new InterviewDAO();

	    static Applicant currentUser = null;

	    public static void main(String[] args) {
	        printBanner();
	        loadOrCreateProfile();
	        mainMenu();
	        DBConnection.closeConnection();
	        System.out.println("\n  👋  Thank you for using Job Application Tracker. Good luck!\n");
	    }

	    // ══════════════════════════════════════════════════════════
	    //  BANNER & PROFILE LOAD
	    // ══════════════════════════════════════════════════════════
	    static void printBanner() {
	        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
	        System.out.println("║        🎯  JOB APPLICATION TRACKER  v1.0                ║");
	        System.out.println("║        Manage Jobs | Apply | Track | Interviews         ║");
	        System.out.println("╚══════════════════════════════════════════════════════════╝\n");
	    }

	    static void loadOrCreateProfile() {
	        try {
	            currentUser = applicantDAO.getFirstProfile();
	            System.out.println("  Welcome back, " + currentUser.getName() + "! 👋");
	        } catch (JobTrackerException e) {
	            System.out.println("  No profile found. Let's set up your profile first!\n");
	            createMyProfile();
	        }
	    }

	    // ══════════════════════════════════════════════════════════
	    //  MAIN MENU
	    // ══════════════════════════════════════════════════════════
	    static void mainMenu() {
	        boolean exit = false;
	        while (!exit) {
	            System.out.println("\n┌──────────────────────── MAIN MENU ───────────────────────┐");
	            System.out.println("│  1. 👤  My Profile                                        │");
	            System.out.println("│  2. 💼  Job Listings                                      │");
	            System.out.println("│  3. 📋  My Applications                                   │");
	            System.out.println("│  4. 📅  Interview Schedule                                │");
	            System.out.println("│  5. 📊  Application Statistics                            │");
	            System.out.println("│  0. 🚪  Exit                                              │");
	            System.out.println("└───────────────────────────────────────────────────────────┘");
	            System.out.print("  Enter choice: ");

	            int choice = readInt();
	            switch (choice) {
	                case 1 -> profileMenu();
	                case 2 -> jobMenu();
	                case 3 -> applicationMenu();
	                case 4 -> interviewMenu();
	                case 5 -> showStats();
	                case 0 -> exit = true;
	                default -> System.out.println("  ⚠  Invalid choice.");
	            }
	        }
	    }

	    // ══════════════════════════════════════════════════════════
	    //  1. MY PROFILE MENU
	    // ══════════════════════════════════════════════════════════
	    static void profileMenu() {
	        System.out.println("\n  ── MY PROFILE ────────────────────────");
	        System.out.println("  1. View Profile");
	        System.out.println("  2. Edit Profile");
	        System.out.println("  3. Delete Profile");
	        System.out.println("  0. Back");
	        System.out.print("  Choice: ");

	        switch (readInt()) {
	            case 1 -> System.out.println(currentUser);
	            case 2 -> editProfile();
	            case 3 -> deleteProfile();
	        }
	    }

	    static void createMyProfile() {
	        try {
	            System.out.print("  Your Name     : "); String name = sc.nextLine().trim();
	            System.out.print("  Email         : "); String email = sc.nextLine().trim();
	            System.out.print("  Phone         : "); String phone = sc.nextLine().trim();
	            System.out.print("  Skills (comma-separated): "); String skillsInput = sc.nextLine().trim();
	            System.out.print("  Resume Summary: "); String summary = sc.nextLine().trim();

	            // String split -> array usage
	            String[] skills = Arrays.stream(skillsInput.split(","))
	                                    .map(String::trim)
	                                    .filter(s -> !s.isEmpty())
	                                    .toArray(String[]::new);

	            Applicant a = new Applicant(0, name, email, phone, skills, summary);
	            applicantDAO.createProfile(a);
	            currentUser = applicantDAO.getFirstProfile();

	        } catch (JobTrackerException e) {
	            System.err.println("  ✘  " + e.getMessage());
	        }
	    }

	    static void editProfile() {
	        try {
	            System.out.println("  (Press ENTER to keep current value)");
	            System.out.print("  Name [" + currentUser.getName() + "]: ");
	            String name = sc.nextLine().trim();
	            if (!name.isEmpty()) currentUser.setName(name);

	            System.out.print("  Email [" + currentUser.getEmail() + "]: ");
	            String email = sc.nextLine().trim();
	            if (!email.isEmpty()) currentUser.setEmail(email);

	            System.out.print("  Phone [" + currentUser.getPhone() + "]: ");
	            String phone = sc.nextLine().trim();
	            if (!phone.isEmpty()) currentUser.setPhone(phone);

	            System.out.print("  Skills [" + currentUser.getSkillsAsString() + "]: ");
	            String skillsInput = sc.nextLine().trim();
	            if (!skillsInput.isEmpty()) {
	                String[] skills = skillsInput.split(",\\s*");
	                currentUser.setSkills(skills);
	            }

	            System.out.print("  Summary [" + currentUser.getResumeSummary() + "]: ");
	            String summary = sc.nextLine().trim();
	            if (!summary.isEmpty()) currentUser.setResumeSummary(summary);

	            applicantDAO.updateProfile(currentUser);

	        } catch (JobTrackerException e) {
	            System.err.println("  ✘  " + e.getMessage());
	        }
	    }

	    static void deleteProfile() {
	        try {
	            System.out.print("  ⚠  Are you sure you want to delete your profile? (yes/no): ");
	            String confirm = sc.nextLine().trim();
	            if (confirm.equalsIgnoreCase("yes")) {
	                applicantDAO.deleteProfile(currentUser.getId());
	                System.out.println("  Profile deleted. Please restart the app.");
	                System.exit(0);
	            }
	        } catch (JobTrackerException e) {
	            System.err.println("  ✘  " + e.getMessage());
	        }
	    }

	    // ══════════════════════════════════════════════════════════
	    //  2. JOB MENU
	    // ══════════════════════════════════════════════════════════
	    static void jobMenu() {
	        boolean back = false;
	        while (!back) {
	            System.out.println("\n  ── JOB LISTINGS ──────────────────────");
	            System.out.println("  1. View All Jobs");
	            System.out.println("  2. Search & Filter Jobs");
	            System.out.println("  3. Add Job (Manual Entry)");
	            System.out.println("  4. Update Job");
	            System.out.println("  5. Delete Job");
	            System.out.println("  6. Apply for a Job");
	            System.out.println("  0. Back");
	            System.out.print("  Choice: ");

	            switch (readInt()) {
	                case 1 -> listAllJobs();
	                case 2 -> searchJobs();
	                case 3 -> addJob();
	                case 4 -> updateJob();
	                case 5 -> deleteJob();
	                case 6 -> applyForJob();
	                case 0 -> back = true;
	                default -> System.out.println("  ⚠  Invalid choice.");
	            }
	        }
	    }

	    static void listAllJobs() {
	        try {
	            List<Job> jobs = jobDAO.getAllJobs();
	            if (jobs.isEmpty()) { System.out.println("  No jobs found."); return; }
	            System.out.println("\n  ── ALL JOBS (" + jobs.size() + ") ─────────────────────────────────");
	            System.out.printf("  %-5s %-22s %-25s %-15s %-12s %-15s%n",
	                              "ID", "Company", "Title", "Location", "Type", "Salary");
	            System.out.println("  " + "─".repeat(95));
	            for (Job j : jobs) System.out.println(j);
	        } catch (JobTrackerException e) {
	            System.err.println("  ✘  " + e.getMessage());
	        }
	    }

	    static void searchJobs() {
	        System.out.print("  Keyword (title/company, press ENTER to skip): "); String kw = sc.nextLine().trim();
	        System.out.print("  Location (press ENTER to skip)              : "); String loc = sc.nextLine().trim();
	        System.out.print("  Job Type [Full-time/Part-time/Internship]    : "); String type = sc.nextLine().trim();
	        try {
	            List<Job> results = jobDAO.searchJobs(
	                kw.isEmpty() ? null : kw,
	                loc.isEmpty() ? null : loc,
	                type.isEmpty() ? null : type
	            );
	            if (results.isEmpty()) { System.out.println("  No matching jobs found."); return; }
	            System.out.println("\n  ── SEARCH RESULTS (" + results.size() + ") ──────────────────────────");
	            for (Job j : results) System.out.println(j);
	        } catch (JobTrackerException e) {
	            System.err.println("  ✘  " + e.getMessage());
	        }
	    }

	    static void addJob() {
	        try {
	            System.out.print("  Company Name : "); String company = sc.nextLine().trim();
	            System.out.print("  Job Title    : "); String title   = sc.nextLine().trim();
	            System.out.print("  Location     : "); String loc     = sc.nextLine().trim();
	            System.out.print("  Salary Range : "); String salary  = sc.nextLine().trim();
	            System.out.print("  Job Type     : "); String type    = sc.nextLine().trim();
	            System.out.print("  Description  : "); String desc    = sc.nextLine().trim();
	            String today = LocalDate.now().toString();

	            // Validate non-empty fields (String methods)
	            if (company.isEmpty() || title.isEmpty())
	                throw new JobTrackerException("Company name and Job title are required.");

	            Job job = new Job(0, company, title, loc, salary, type, desc, today);
	            jobDAO.addJob(job);

	        } catch (JobTrackerException e) {
	            System.err.println("  ✘  " + e.getMessage());
	        }
	    }

	    static void updateJob() {
	        try {
	            listAllJobs();
	            System.out.print("  Enter Job ID to update: ");
	            int id = readInt();
	            Job job = jobDAO.getJobById(id);

	            System.out.println("  (Press ENTER to keep current value)");
	            System.out.print("  Company [" + job.getCompanyName() + "]: ");
	            String c = sc.nextLine().trim(); if (!c.isEmpty()) job.setCompanyName(c);

	            System.out.print("  Title [" + job.getJobTitle() + "]: ");
	            String t = sc.nextLine().trim(); if (!t.isEmpty()) job.setJobTitle(t);

	            System.out.print("  Location [" + job.getLocation() + "]: ");
	            String l = sc.nextLine().trim(); if (!l.isEmpty()) job.setLocation(l);

	            System.out.print("  Salary [" + job.getSalaryRange() + "]: ");
	            String s = sc.nextLine().trim(); if (!s.isEmpty()) job.setSalaryRange(s);

	            System.out.print("  Type [" + job.getJobType() + "]: ");
	            String ty = sc.nextLine().trim(); if (!ty.isEmpty()) job.setJobType(ty);

	            System.out.print("  Description [" + job.getDescription() + "]: ");
	            String d = sc.nextLine().trim(); if (!d.isEmpty()) job.setDescription(d);

	            jobDAO.updateJob(job);

	        } catch (JobTrackerException e) {
	            System.err.println("  ✘  " + e.getMessage());
	        }
	    }

	    static void deleteJob() {
	        try {
	            listAllJobs();
	            System.out.print("  Enter Job ID to delete: ");
	            int id = readInt();
	            jobDAO.deleteJob(id);
	        } catch (JobTrackerException e) {
	            System.err.println("  ✘  " + e.getMessage());
	        }
	    }

	    static void applyForJob() {
	        try {
	            listAllJobs();
	            System.out.print("  Enter Job ID to apply: ");
	            int jobId = readInt();
	            jobDAO.getJobById(jobId); // Validate job exists

	            System.out.print("  Notes (optional): "); String notes = sc.nextLine().trim();
	            String today = LocalDate.now().toString();

	            Application app = new Application(0, currentUser.getId(), jobId, "Applied", today, notes);
	            appDAO.applyForJob(app);

	        } catch (JobTrackerException e) {
	            System.err.println("  ✘  " + e.getMessage());
	        }
	    }

	    // ══════════════════════════════════════════════════════════
	    //  3. APPLICATIONS MENU
	    // ══════════════════════════════════════════════════════════
	    static void applicationMenu() {
	        boolean back = false;
	        while (!back) {
	            System.out.println("\n  ── MY APPLICATIONS ───────────────────");
	            System.out.println("  1. View All My Applications");
	            System.out.println("  2. Filter by Status");
	            System.out.println("  3. Update Application Status");
	            System.out.println("  4. Delete Application");
	            System.out.println("  0. Back");
	            System.out.print("  Choice: ");

	            switch (readInt()) {
	                case 1 -> listMyApplications();
	                case 2 -> filterByStatus();
	                case 3 -> updateAppStatus();
	                case 4 -> deleteApplication();
	                case 0 -> back = true;
	                default -> System.out.println("  ⚠  Invalid choice.");
	            }
	        }
	    }

	    static void listMyApplications() {
	        try {
	            List<Application> apps = appDAO.getMyApplications(currentUser.getId());
	            if (apps.isEmpty()) { System.out.println("  No applications yet. Apply for jobs first!"); return; }
	            System.out.println("\n  ── MY APPLICATIONS (" + apps.size() + ") ─────────────────────");
	            for (Application a : apps) System.out.println(a);
	        } catch (JobTrackerException e) {
	            System.err.println("  ✘  " + e.getMessage());
	        }
	    }

	    static void filterByStatus() {
	        System.out.println("  Statuses: " + Arrays.toString(Application.VALID_STATUSES));
	        System.out.print("  Filter by status: ");
	        String status = sc.nextLine().trim();
	        try {
	            List<Application> apps = appDAO.filterByStatus(currentUser.getId(), status);
	            if (apps.isEmpty()) { System.out.println("  No applications with status: " + status); return; }
	            System.out.println("\n  ── FILTERED RESULTS ──────────────────────────────");
	            for (Application a : apps) System.out.println(a);
	        } catch (JobTrackerException e) {
	            System.err.println("  ✘  " + e.getMessage());
	        }
	    }

	    static void updateAppStatus() {
	        try {
	            listMyApplications();
	            System.out.print("  Enter Application ID: ");
	            int id = readInt();
	            System.out.println("  Valid statuses: " + Arrays.toString(Application.VALID_STATUSES));
	            System.out.print("  New Status: ");
	            String status = sc.nextLine().trim();
	            appDAO.updateStatus(id, status);
	        } catch (JobTrackerException e) {
	            System.err.println("  ✘  " + e.getMessage());
	        }
	    }

	    static void deleteApplication() {
	        try {
	            listMyApplications();
	            System.out.print("  Enter Application ID to delete: ");
	            int id = readInt();
	            appDAO.deleteApplication(id);
	        } catch (JobTrackerException e) {
	            System.err.println("  ✘  " + e.getMessage());
	        }
	    }

	    // ══════════════════════════════════════════════════════════
	    //  4. INTERVIEW MENU
	    // ══════════════════════════════════════════════════════════
	    static void interviewMenu() {
	        boolean back = false;
	        while (!back) {
	            System.out.println("\n  ── INTERVIEWS ────────────────────────");
	            System.out.println("  1. View All Interviews");
	            System.out.println("  2. Upcoming Interviews");
	            System.out.println("  3. Schedule New Interview");
	            System.out.println("  4. Update Interview Result");
	            System.out.println("  5. Delete Interview");
	            System.out.println("  0. Back");
	            System.out.print("  Choice: ");

	            switch (readInt()) {
	                case 1 -> listAllInterviews();
	                case 2 -> upcomingInterviews();
	                case 3 -> scheduleInterview();
	                case 4 -> updateInterviewResult();
	                case 5 -> deleteInterview();
	                case 0 -> back = true;
	                default -> System.out.println("  ⚠  Invalid choice.");
	            }
	        }
	    }

	    static void listAllInterviews() {
	        try {
	            List<Interview> ivs = interviewDAO.getAllInterviews(currentUser.getId());
	            if (ivs.isEmpty()) { System.out.println("  No interviews scheduled."); return; }
	            System.out.println("\n  ── ALL INTERVIEWS (" + ivs.size() + ") ──────────────────────────");
	            for (Interview iv : ivs) System.out.println(iv);
	        } catch (JobTrackerException e) {
	            System.err.println("  ✘  " + e.getMessage());
	        }
	    }

	    static void upcomingInterviews() {
	        try {
	            List<Interview> ivs = interviewDAO.getUpcomingInterviews(currentUser.getId());
	            if (ivs.isEmpty()) { System.out.println("  No upcoming interviews. Keep applying!"); return; }
	            System.out.println("\n  🔔 UPCOMING INTERVIEWS (" + ivs.size() + ") ──────────────────────");
	            for (Interview iv : ivs) System.out.println(iv);
	        } catch (JobTrackerException e) {
	            System.err.println("  ✘  " + e.getMessage());
	        }
	    }

	    static void scheduleInterview() {
	        try {
	            listMyApplications();
	            System.out.print("  Enter Application ID: ");
	            int appId = readInt();
	            appDAO.getApplicationById(appId); // validate

	            System.out.print("  Interview Date (YYYY-MM-DD): "); String date = sc.nextLine().trim();
	            System.out.print("  Interview Time (e.g. 10:00 AM): "); String time = sc.nextLine().trim();
	            System.out.println("  Mode options: " + Arrays.toString(Interview.MODES));
	            System.out.print("  Mode: "); String mode = sc.nextLine().trim();
	            System.out.print("  Interviewer Name: "); String name = sc.nextLine().trim();
	            System.out.print("  Notes: "); String notes = sc.nextLine().trim();

	            // Validate date not empty (String check)
	            if (date.isEmpty() || time.isEmpty())
	                throw new JobTrackerException("Date and Time are required for scheduling.");

	            Interview iv = new Interview(0, appId, date, time, mode, name, notes, "Pending");
	            interviewDAO.scheduleInterview(iv);

	        } catch (JobTrackerException e) {
	            System.err.println("  ✘  " + e.getMessage());
	        }
	    }

	    static void updateInterviewResult() {
	        try {
	            listAllInterviews();
	            System.out.print("  Enter Interview ID: ");
	            int id = readInt();
	            System.out.print("  Result [Pending/Passed/Failed]: ");
	            String result = sc.nextLine().trim();
	            interviewDAO.updateResult(id, result);
	        } catch (JobTrackerException e) {
	            System.err.println("  ✘  " + e.getMessage());
	        }
	    }

	    static void deleteInterview() {
	        try {
	            listAllInterviews();
	            System.out.print("  Enter Interview ID to delete: ");
	            int id = readInt();
	            interviewDAO.deleteInterview(id);
	        } catch (JobTrackerException e) {
	            System.err.println("  ✘  " + e.getMessage());
	        }
	    }

	    // ══════════════════════════════════════════════════════════
	    //  5. STATISTICS
	    // ══════════════════════════════════════════════════════════
	    static void showStats() {
	        try {
	            System.out.println("\n  📊 DASHBOARD ─────────────────────────────────────────");
	            System.out.println(currentUser);
	            appDAO.printStats(currentUser.getId());
	            System.out.println("\n  ─── Upcoming Interviews ──────────────────────────────");
	            upcomingInterviews();
	        } catch (Exception e) {
	            System.err.println("  ✘  " + e.getMessage());
	        }
	    }

	    // ══════════════════════════════════════════════════════════
	    //  UTILITY - Safe int reader with exception handling
	    // ══════════════════════════════════════════════════════════
	    static int readInt() {
	        while (true) {
	            try {
	                String line = sc.nextLine().trim();
	                return Integer.parseInt(line);
	            } catch (NumberFormatException e) {
	                System.out.print("  ⚠  Please enter a valid number: ");
	            }
	        }
	    }
	}