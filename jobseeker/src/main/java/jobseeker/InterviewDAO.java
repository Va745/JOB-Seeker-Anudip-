package jobseekear;

	import java.sql.*;
	import java.util.ArrayList;
	import java.util.List;

	/**
	 * DAO for Interview scheduling - CRUD.
	 */
	public class InterviewDAO {

	    // ── CREATE ────────────────────────────────────────────────────
	    public void scheduleInterview(Interview iv) throws JobTrackerException {
	        String sql = "INSERT INTO interviews (application_id, interview_date, interview_time, mode, interviewer_name, notes, result) VALUES (?,?,?,?,?,?,?)";
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {

	            ps.setInt(1, iv.getApplicationId());
	            ps.setString(2, iv.getInterviewDate());
	            ps.setString(3, iv.getInterviewTime());
	            ps.setString(4, iv.getMode());
	            ps.setString(5, iv.getInterviewerName());
	            ps.setString(6, iv.getNotes());
	            ps.setString(7, "Pending");
	            ps.executeUpdate();
	            System.out.println("  ✔  Interview scheduled!");

	        } catch (SQLException e) {
	            throw new JobTrackerException("Error scheduling interview: " + e.getMessage(), e);
	        }
	    }

	    // ── READ ALL ──────────────────────────────────────────────────
	    public List<Interview> getAllInterviews(int applicantId) throws JobTrackerException {
	        String sql = "SELECT i.*, j.company_name, j.job_title FROM interviews i " +
	                     "JOIN applications a ON i.application_id = a.id " +
	                     "JOIN jobs j ON a.job_id = j.id " +
	                     "WHERE a.applicant_id = ? ORDER BY i.interview_date ASC";
	        List<Interview> list = new ArrayList<>();
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {

	            ps.setInt(1, applicantId);
	            ResultSet rs = ps.executeQuery();
	            while (rs.next()) {
	                Interview iv = mapRow(rs);
	                iv.setCompanyName(rs.getString("company_name"));
	                iv.setJobTitle(rs.getString("job_title"));
	                list.add(iv);
	            }
	        } catch (SQLException e) {
	            throw new JobTrackerException("Error fetching interviews: " + e.getMessage(), e);
	        }
	        return list;
	    }

	    // ── READ UPCOMING ─────────────────────────────────────────────
	    public List<Interview> getUpcomingInterviews(int applicantId) throws JobTrackerException {
	        String sql = "SELECT i.*, j.company_name, j.job_title FROM interviews i " +
	                     "JOIN applications a ON i.application_id = a.id " +
	                     "JOIN jobs j ON a.job_id = j.id " +
	                     "WHERE a.applicant_id = ? AND i.interview_date >= CURDATE() " +
	                     "ORDER BY i.interview_date ASC";
	        List<Interview> list = new ArrayList<>();
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {

	            ps.setInt(1, applicantId);
	            ResultSet rs = ps.executeQuery();
	            while (rs.next()) {
	                Interview iv = mapRow(rs);
	                iv.setCompanyName(rs.getString("company_name"));
	                iv.setJobTitle(rs.getString("job_title"));
	                list.add(iv);
	            }
	        } catch (SQLException e) {
	            throw new JobTrackerException("Error fetching upcoming interviews: " + e.getMessage(), e);
	        }
	        return list;
	    }

	    // ── UPDATE RESULT ─────────────────────────────────────────────
	    public void updateResult(int id, String result) throws JobTrackerException {
	        String sql = "UPDATE interviews SET result=? WHERE id=?";
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {

	            ps.setString(1, result);
	            ps.setInt(2, id);
	            int rows = ps.executeUpdate();
	            if (rows == 0) throw new RecordNotFoundException("Interview ID " + id + " not found.");
	            System.out.println("  ✔  Interview result updated to: " + result);

	        } catch (SQLException e) {
	            throw new JobTrackerException("Error updating result: " + e.getMessage(), e);
	        }
	    }

	    // ── DELETE ────────────────────────────────────────────────────
	    public void deleteInterview(int id) throws JobTrackerException {
	        String sql = "DELETE FROM interviews WHERE id = ?";
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {

	            ps.setInt(1, id);
	            int rows = ps.executeUpdate();
	            if (rows == 0) throw new RecordNotFoundException("Interview ID " + id + " not found.");
	            System.out.println("  ✔  Interview removed.");

	        } catch (SQLException e) {
	            throw new JobTrackerException("Error deleting interview: " + e.getMessage(), e);
	        }
	    }

	    private Interview mapRow(ResultSet rs) throws SQLException {
	        return new Interview(
	            rs.getInt("id"),
	            rs.getInt("application_id"),
	            rs.getString("interview_date"),
	            rs.getString("interview_time"),
	            rs.getString("mode"),
	            rs.getString("interviewer_name"),
	            rs.getString("notes"),
	            rs.getString("result")
	        );
	    }


}
