import java.sql.*;
import java.util.ArrayList;
import java.util.List;

class ActivityDAOImpl implements ActivityDAO {
    @Override
    public void saveActivity(Activity a) throws SQLException {
        String sql = "INSERT INTO activities(activity_id, club_id, title, schedule_date, venue, max_capacity, status) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, a.getActivityId());
            ps.setString(2, a.getClubId());
            ps.setString(3, a.getTitle());
            ps.setDate(4, Date.valueOf(a.getScheduleDate()));
            ps.setString(5, a.getVenue());
            ps.setInt(6, a.getMaxCapacity());
            ps.setString(7, a.getStatus());
            ps.executeUpdate();
        }
    }

    @Override
    public void updateStatus(String activityId, String status) throws SQLException {
        String sql = "UPDATE activities SET status = ? WHERE activity_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setString(2, activityId);
            ps.executeUpdate();
        }
    }

    @Override
    public List<Activity> findAll() throws SQLException {
        List<Activity> list = new ArrayList<>();
        String sql = "SELECT activity_id, club_id, title, schedule_date, venue, max_capacity, status FROM activities";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Activity(rs.getString(1), rs.getString(2), rs.getString(3),
                                      String.valueOf(rs.getDate(4)), rs.getString(5),
                                      rs.getInt(6), rs.getString(7)));
            }
        }
        return list;
    }
}
