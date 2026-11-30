import java.sql.*;
import java.util.ArrayList;
import java.util.List;

class MembershipDAOImpl implements MembershipDAO {
    @Override
    public void saveMembership(String studentId, String clubId) throws SQLException {
        String addStudent = "INSERT IGNORE INTO students(student_id, full_name) VALUES (?, ?)";
        String sql = "INSERT INTO memberships(student_id, club_id, join_date, status) "
                   + "VALUES (?, ?, CURDATE(), 'ACTIVE')";
        try (Connection con = DBConnection.getConnection()) {
            try (PreparedStatement ps = con.prepareStatement(addStudent)) {
                ps.setString(1, studentId);
                ps.setString(2, studentId);        // name not asked in the menu, ID is used as name
                ps.executeUpdate();
            }
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, studentId);
                ps.setString(2, clubId);
                ps.executeUpdate();
            }
        }
    }

    @Override
    public List<Membership> findAll() throws SQLException {
        List<Membership> list = new ArrayList<>();
        String sql = "SELECT student_id, club_id, join_date, status FROM memberships";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Membership(rs.getString(1), rs.getString(2),
                                        String.valueOf(rs.getDate(3)), rs.getString(4)));
            }
        }
        return list;
    }
}
