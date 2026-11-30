import java.sql.SQLException;
import java.util.List;

interface ActivityDAO {
    void saveActivity(Activity a) throws SQLException;
    void updateStatus(String activityId, String status) throws SQLException;
    List<Activity> findAll() throws SQLException;
}
