import java.sql.SQLException;
import java.util.List;

interface ParticipationDAO {
    void saveParticipation(String activityId, String studentId) throws SQLException;
    void markAttended(String activityId, String studentId) throws SQLException;
    List<Participation> findAll() throws SQLException;
}
