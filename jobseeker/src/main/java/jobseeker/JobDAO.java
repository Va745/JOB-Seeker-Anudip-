package jobseekear;

	import java.sql.*;
	import java.util.ArrayList;
	import java.util.List;

	/**
	 * DAO for Job listings - CRUD + Search & Filter.
	 */
	public class JobDAO {

	    // ── CREATE ────────────────────────────────────────────────────
	    public void addJob(Job job) throws JobTrackerException {
	        String sql = "INSERT INTO jobs (company_name, job_title, location, salary_range, job_type, description, posted_date) VALUES (?,?,?,?,?,?,?)";
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {

	            ps.setString(1, job.getCompanyName());
	            ps.setString(2, job.getJobTitle());
	            ps.setString(3, job.getLocation());
	            ps.setString(4, job.getSalaryRange());
	            ps.setString(5, job.getJobType());
	            ps.setString(6, job.getDescription());
	            ps.setString(7, job.getPostedDate());
	            ps.executeUpdate();
	            System.out.println("  ✔  Job listing added!");

	        } catch (SQLException e) {
	            throw new JobTrackerException("Error adding job: " + e.getMessage(), e);
	        }
	    }

	    // ── READ ALL ──────────────────────────────────────────────────
	    public List<Job> getAllJobs() throws JobTrackerException {
	        List<Job> jobs = new ArrayList<>();
	        String sql = "SELECT * FROM jobs ORDER BY posted_date DESC";
	        try (Connection conn = DBConnection.getConnection();
	             Statement st = conn.createStatement();
	             ResultSet rs = st.executeQuery(sql)) {

	            while (rs.next()) jobs.add(mapRow(rs));

	        } catch (SQLException e) {
	            throw new JobTrackerException("Error fetching jobs: " + e.getMessage(), e);
	        }
	        return jobs;
	    }

	    // ── READ BY ID ────────────────────────────────────────────────
	    public Job getJobById(int id) throws JobTrackerException {
	        String sql = "SELECT * FROM jobs WHERE id = ?";
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {

	            ps.setInt(1, id);
	            ResultSet rs = ps.executeQuery();
	            if (!rs.next()) throw new RecordNotFoundException("Job ID " + id + " not found.");
	            return mapRow(rs);

	        } catch (SQLException e) {
	            throw new JobTrackerException("Error fetching job: " + e.getMessage(), e);
	        }
	    }

	    // ── SEARCH & FILTER ───────────────────────────────────────────
	    public List<Job> searchJobs(String keyword, String location, String jobType)
	            throws JobTrackerException {

	        // Build dynamic query using StringBuilder (String manipulation)
	        StringBuilder sql = new StringBuilder("SELECT * FROM jobs WHERE 1=1");
	        List<String> params = new ArrayList<>();

	        if (keyword != null && !keyword.trim().isEmpty()) {
	            sql.append(" AND (LOWER(company_name) LIKE ? OR LOWER(job_title) LIKE ? OR LOWER(description) LIKE ?)");
	            String kw = "%" + keyword.toLowerCase() + "%";
	            params.add(kw); params.add(kw); params.add(kw);
	        }
	        if (location != null && !location.trim().isEmpty()) {
	            sql.append(" AND LOWER(location) LIKE ?");
	            params.add("%" + location.toLowerCase() + "%");
	        }
	        if (jobType != null && !jobType.trim().isEmpty()) {
	            sql.append(" AND LOWER(job_type) LIKE ?");
	            params.add("%" + jobType.toLowerCase() + "%");
	        }
	        sql.append(" ORDER BY posted_date DESC");

	        List<Job> jobs = new ArrayList<>();
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

	            for (int i = 0; i < params.size(); i++) {
	                ps.setString(i + 1, params.get(i));
	            }
	            ResultSet rs = ps.executeQuery();
	            while (rs.next()) jobs.add(mapRow(rs));

	        } catch (SQLException e) {
	            throw new JobTrackerException("Error searching jobs: " + e.getMessage(), e);
	        }
	        return jobs;
	    }

	    // ── UPDATE ────────────────────────────────────────────────────
	    public void updateJob(Job job) throws JobTrackerException {
	        String sql = "UPDATE jobs SET company_name=?, job_title=?, location=?, salary_range=?, job_type=?, description=? WHERE id=?";
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {

	            ps.setString(1, job.getCompanyName());
	            ps.setString(2, job.getJobTitle());
	            ps.setString(3, job.getLocation());
	            ps.setString(4, job.getSalaryRange());
	            ps.setString(5, job.getJobType());
	            ps.setString(6, job.getDescription());
	            ps.setInt(7, job.getId());

	            int rows = ps.executeUpdate();
	            if (rows == 0) throw new RecordNotFoundException("Job ID " + job.getId() + " not found.");
	            System.out.println("  ✔  Job updated!");

	        } catch (SQLException e) {
	            throw new JobTrackerException("Error updating job: " + e.getMessage(), e);
	        }
	    }

	    // ── DELETE ────────────────────────────────────────────────────
	    public void deleteJob(int id) throws JobTrackerException {
	        String sql = "DELETE FROM jobs WHERE id = ?";
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {

	            ps.setInt(1, id);
	            int rows = ps.executeUpdate();
	            if (rows == 0) throw new RecordNotFoundException("Job ID " + id + " not found.");
	            System.out.println("  ✔  Job deleted.");

	        } catch (SQLException e) {
	            throw new JobTrackerException("Error deleting job: " + e.getMessage(), e);
	        }
	    }

	    // ── HELPER ───────────────────────────────────────────────────
	    private Job mapRow(ResultSet rs) throws SQLException {
	        return new Job(
	            rs.getInt("id"),
	            rs.getString("company_name"),
	            rs.getString("job_title"),
	            rs.getString("location"),
	            rs.getString("salary_range"),
	            rs.getString("job_type"),
	            rs.getString("description"),
	            rs.getString("posted_date")
	        );
	    }

}
