import java.sql.*;
import java.util.ArrayList;
import java.util.List;

class ClubDAOImpl implements ClubDAO {
    @Override
    public void saveClub(Club c) throws SQLException {
        String sql = "INSERT INTO clubs(club_id, club_name, category, coordinator, max_members) "
                   + "VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getClubId());
            ps.setString(2, c.getClubName());
            ps.setString(3, c.getCategory());
            ps.setString(4, c.getFacultyCoordinator());
            ps.setInt(5, c.getMaxMembers());
            ps.executeUpdate();
        }
    }

    @Override
    public List<Club> findAll() throws SQLException {
        List<Club> list = new ArrayList<>();
        String sql = "SELECT club_id, club_name, category, coordinator, max_members FROM clubs";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Club(rs.getString(1), rs.getString(2), rs.getString(3),
                                  rs.getString(4), rs.getInt(5)));
            }
        }
        return list;
    }
}
