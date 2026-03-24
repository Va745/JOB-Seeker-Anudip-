package jobseekear;

	import java.sql.*;
	import java.util.ArrayList;
	import java.util.List;

	/**
	 * DAO for Job Applications - CRUD + Status Update.
	 */
	public class ApplicationDAO {

	    // ── CREATE ────────────────────────────────────────────────────
	    public void applyForJob(Application app) throws JobTrackerException {
	        String sql = "INSERT INTO applications (applicant_id, job_id, status, applied_date, notes) VALUES (?,?,?,?,?)";
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {

	            ps.setInt(1, app.getApplicantId());
	            ps.setInt(2, app.getJobId());
	            ps.setString(3, app.getStatus());
	            ps.setString(4, app.getAppliedDate());
	            ps.setString(5, app.getNotes());
	            ps.executeUpdate();
	            System.out.println("  ✔  Application submitted!");

	        } catch (SQLException e) {
	            throw new JobTrackerException("Error applying for job: " + e.getMessage(), e);
	        }
	    }

	    // ── READ ALL (for applicant) ──────────────────────────────────
	    public List<Application> getMyApplications(int applicantId) throws JobTrackerException {
	        String sql = "SELECT a.*, j.company_name, j.job_title FROM applications a " +
	                     "JOIN jobs j ON a.job_id = j.id WHERE a.applicant_id = ? ORDER BY a.applied_date DESC";
	        List<Application> list = new ArrayList<>();
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {

	            ps.setInt(1, applicantId);
	            ResultSet rs = ps.executeQuery();
	            while (rs.next()) {
	                Application app = mapRow(rs);
	                app.setCompanyName(rs.getString("company_name"));
	                app.setJobTitle(rs.getString("job_title"));
	                list.add(app);
	            }
	        } catch (SQLException e) {
	            throw new JobTrackerException("Error fetching applications: " + e.getMessage(), e);
	        }
	        return list;
	    }

	    // ── READ BY ID ────────────────────────────────────────────────
	    public Application getApplicationById(int id) throws JobTrackerException {
	        String sql = "SELECT a.*, j.company_name, j.job_title FROM applications a " +
	                     "JOIN jobs j ON a.job_id = j.id WHERE a.id = ?";
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {

	            ps.setInt(1, id);
	            ResultSet rs = ps.executeQuery();
	            if (!rs.next()) throw new RecordNotFoundException("Application ID " + id + " not found.");
	            Application app = mapRow(rs);
	            app.setCompanyName(rs.getString("company_name"));
	            app.setJobTitle(rs.getString("job_title"));
	            return app;

	        } catch (SQLException e) {
	            throw new JobTrackerException("Error fetching application: " + e.getMessage(), e);
	        }
	    }

	    // ── UPDATE STATUS ─────────────────────────────────────────────
	    public void updateStatus(int id, String newStatus) throws JobTrackerException {
	        if (!Application.isValidStatus(newStatus))
	            throw new JobTrackerException("Invalid status: " + newStatus +
	                    ". Valid: Applied, Shortlisted, Interview, Offered, Rejected");

	        String sql = "UPDATE applications SET status=? WHERE id=?";
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {

	            ps.setString(1, newStatus);
	            ps.setInt(2, id);
	            int rows = ps.executeUpdate();
	            if (rows == 0) throw new RecordNotFoundException("Application ID " + id + " not found.");
	            System.out.println("  ✔  Status updated to: " + newStatus);

	        } catch (SQLException e) {
	            throw new JobTrackerException("Error updating status: " + e.getMessage(), e);
	        }
	    }

	    // ── DELETE ────────────────────────────────────────────────────
	    public void deleteApplication(int id) throws JobTrackerException {
	        String sql = "DELETE FROM applications WHERE id = ?";
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {

	            ps.setInt(1, id);
	            int rows = ps.executeUpdate();
	            if (rows == 0) throw new RecordNotFoundException("Application ID " + id + " not found.");
	            System.out.println("  ✔  Application removed.");

	        } catch (SQLException e) {
	            throw new JobTrackerException("Error deleting application: " + e.getMessage(), e);
	        }
	    }

	    // ── FILTER BY STATUS ──────────────────────────────────────────
	    public List<Application> filterByStatus(int applicantId, String status) throws JobTrackerException {
	        String sql = "SELECT a.*, j.company_name, j.job_title FROM applications a " +
	                     "JOIN jobs j ON a.job_id = j.id WHERE a.applicant_id = ? AND a.status = ?";
	        List<Application> list = new ArrayList<>();
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {

	            ps.setInt(1, applicantId);
	            ps.setString(2, status);
	            ResultSet rs = ps.executeQuery();
	            while (rs.next()) {
	                Application app = mapRow(rs);
	                app.setCompanyName(rs.getString("company_name"));
	                app.setJobTitle(rs.getString("job_title"));
	                list.add(app);
	            }
	        } catch (SQLException e) {
	            throw new JobTrackerException("Error filtering applications: " + e.getMessage(), e);
	        }
	        return list;
	    }

	    // ── STATISTICS ────────────────────────────────────────────────
	    public void printStats(int applicantId) throws JobTrackerException {
	        String sql = "SELECT status, COUNT(*) as cnt FROM applications WHERE applicant_id=? GROUP BY status";
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {

	            ps.setInt(1, applicantId);
	            ResultSet rs = ps.executeQuery();
	            System.out.println("\n  ─── Application Statistics ───────────────");
	            int total = 0;
	            while (rs.next()) {
	                String st = rs.getString("status");
	                int cnt = rs.getInt("cnt");
	                total += cnt;
	                System.out.printf("  %-15s : %d%n", st, cnt);
	            }
	            System.out.println("  ─────────────────────────────────────────");
	            System.out.printf("  %-15s : %d%n", "TOTAL", total);

	        } catch (SQLException e) {
	            throw new JobTrackerException("Error fetching stats: " + e.getMessage(), e);
	        }
	    }

	    private Application mapRow(ResultSet rs) throws SQLException {
	        return new Application(
	            rs.getInt("id"),
	            rs.getInt("applicant_id"),
	            rs.getInt("job_id"),
	            rs.getString("status"),
	            rs.getString("applied_date"),
	            rs.getString("notes")
	        );
	    }

}
