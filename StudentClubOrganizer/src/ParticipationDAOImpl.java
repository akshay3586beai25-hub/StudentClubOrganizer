import java.sql.*;
import java.util.ArrayList;
import java.util.List;

class ParticipationDAOImpl implements ParticipationDAO {
    @Override
    public void saveParticipation(String activityId, String studentId) throws SQLException {
        String addStudent = "INSERT IGNORE INTO students(student_id, full_name) VALUES (?, ?)";
        String sql = "INSERT INTO participation(activity_id, student_id, attended) VALUES (?, ?, FALSE)";
        try (Connection con = DBConnection.getConnection()) {
            try (PreparedStatement ps = con.prepareStatement(addStudent)) {
                ps.setString(1, studentId);
                ps.setString(2, studentId);
                ps.executeUpdate();
            }
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, activityId);
                ps.setString(2, studentId);
                ps.executeUpdate();
            }
        }
    }

    @Override
    public void markAttended(String activityId, String studentId) throws SQLException {
        String sql = "UPDATE participation SET attended = TRUE WHERE activity_id = ? AND student_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, activityId);
            ps.setString(2, studentId);
            ps.executeUpdate();
        }
    }

    @Override
    public List<Participation> findAll() throws SQLException {
        List<Participation> list = new ArrayList<>();
        String sql = "SELECT activity_id, student_id, attended FROM participation";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Participation(rs.getString(1), rs.getString(2), rs.getBoolean(3)));
            }
        }
        return list;
    }
}
