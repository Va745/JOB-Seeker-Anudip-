package jobseekear;
import java.sql.*;

	/**
	 * DAO for Applicant (your profile) CRUD operations.
	 */
	public class ApplicantDAO {

	    // ── CREATE ────────────────────────────────────────────────────
	    public void createProfile(Applicant a) throws JobTrackerException {
	        String sql = "INSERT INTO applicant (name, email, phone, skills, resume_summary) VALUES (?,?,?,?,?)";
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {

	            ps.setString(1, a.getName());
	            ps.setString(2, a.getEmail());
	            ps.setString(3, a.getPhone());
	            ps.setString(4, a.getSkillsAsString());
	            ps.setString(5, a.getResumeSummary());
	            ps.executeUpdate();
	            System.out.println("  ✔  Profile created successfully!");

	        } catch (SQLException e) {
	            throw new JobTrackerException("Error creating profile: " + e.getMessage(), e);
	        }
	    }

	    // ── READ (by ID) ──────────────────────────────────────────────
	    public Applicant getProfile(int id) throws JobTrackerException {
	        String sql = "SELECT * FROM applicant WHERE id = ?";
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {

	            ps.setInt(1, id);
	            ResultSet rs = ps.executeQuery();

	            if (!rs.next()) throw new RecordNotFoundException("No profile found with ID: " + id);

	            return mapRow(rs);

	        } catch (SQLException e) {
	            throw new JobTrackerException("Error fetching profile: " + e.getMessage(), e);
	        }
	    }

	    // ── READ FIRST (single-user app) ──────────────────────────────
	    public Applicant getFirstProfile() throws JobTrackerException {
	        String sql = "SELECT * FROM applicant ORDER BY id LIMIT 1";
	        try (Connection conn = DBConnection.getConnection();
	             Statement st = conn.createStatement();
	             ResultSet rs = st.executeQuery(sql)) {

	            if (!rs.next()) throw new RecordNotFoundException("No profile found. Please create your profile first.");
	            return mapRow(rs);

	        } catch (SQLException e) {
	            throw new JobTrackerException("Error fetching profile: " + e.getMessage(), e);
	        }
	    }

	    // ── UPDATE ────────────────────────────────────────────────────
	    public void updateProfile(Applicant a) throws JobTrackerException {
	        String sql = "UPDATE applicant SET name=?, email=?, phone=?, skills=?, resume_summary=? WHERE id=?";
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {

	            ps.setString(1, a.getName());
	            ps.setString(2, a.getEmail());
	            ps.setString(3, a.getPhone());
	            ps.setString(4, a.getSkillsAsString());
	            ps.setString(5, a.getResumeSummary());
	            ps.setInt(6, a.getId());

	            int rows = ps.executeUpdate();
	            if (rows == 0) throw new RecordNotFoundException("Profile ID " + a.getId() + " not found.");
	            System.out.println("  ✔  Profile updated successfully!");

	        } catch (SQLException e) {
	            throw new JobTrackerException("Error updating profile: " + e.getMessage(), e);
	        }
	    }

	    // ── DELETE ────────────────────────────────────────────────────
	    public void deleteProfile(int id) throws JobTrackerException {
	        String sql = "DELETE FROM applicant WHERE id = ?";
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql)) {

	            ps.setInt(1, id);
	            int rows = ps.executeUpdate();
	            if (rows == 0) throw new RecordNotFoundException("Profile ID " + id + " not found.");
	            System.out.println("  ✔  Profile deleted.");

	        } catch (SQLException e) {
	            throw new JobTrackerException("Error deleting profile: " + e.getMessage(), e);
	        }
	    }

	    // ── HELPER ───────────────────────────────────────────────────
	    private Applicant mapRow(ResultSet rs) throws SQLException {
	        String skillsStr = rs.getString("skills");
	        String[] skillsArr = (skillsStr != null && !skillsStr.isEmpty())
	                             ? skillsStr.split(",\\s*")
	                             : new String[0];
	        return new Applicant(
	            rs.getInt("id"),
	            rs.getString("name"),
	            rs.getString("email"),
	            rs.getString("phone"),
	            skillsArr,
	            rs.getString("resume_summary")
	        );
	    }
	}
