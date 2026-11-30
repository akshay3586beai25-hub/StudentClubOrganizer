import java.sql.SQLException;
import java.util.List;

interface MembershipDAO {
    void saveMembership(String studentId, String clubId) throws SQLException;
    List<Membership> findAll() throws SQLException;
}
