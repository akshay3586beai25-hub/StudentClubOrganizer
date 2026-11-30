import java.sql.SQLException;
import java.util.List;

interface ClubDAO {
    void saveClub(Club club) throws SQLException;
    List<Club> findAll() throws SQLException;
}
