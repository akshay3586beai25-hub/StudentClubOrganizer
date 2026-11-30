import java.sql.SQLException;
import java.util.*;

public class ClubService {
    private Map<String, Club> clubMap = new HashMap<>();
    private Map<String, Activity> activityMap = new HashMap<>();
    private Map<String, Set<String>> participants = new HashMap<>();   // activityId -> student IDs
    private ArrayList<Activity> activities = new ArrayList<>();

    private ClubDAO clubDAO;
    private ActivityDAO activityDAO;
    private MembershipDAO membershipDAO;
    private ParticipationDAO participationDAO;

    public ClubService(ClubDAO clubDAO, ActivityDAO activityDAO,
                       MembershipDAO membershipDAO, ParticipationDAO participationDAO) throws SQLException {
        this.clubDAO = clubDAO;
        this.activityDAO = activityDAO;
        this.membershipDAO = membershipDAO;
        this.participationDAO = participationDAO;
        loadFromDatabase();
    }

    // Loads saved records from MySQL so data stays after the program is closed
    private void loadFromDatabase() throws SQLException {
        for (Club c : clubDAO.findAll()) {
            clubMap.put(c.getClubId(), c);
        }
        for (Activity a : activityDAO.findAll()) {
            activityMap.put(a.getActivityId(), a);
            activities.add(a);
            participants.put(a.getActivityId(), new HashSet<>());
        }
        for (Membership m : membershipDAO.findAll()) {
            Club c = clubMap.get(m.getClubId());
            if (c != null) c.getMemberIds().add(m.getStudentId());
        }
        for (Participation p : participationDAO.findAll()) {
            Activity a = activityMap.get(p.getActivityId());
            if (a != null && participants.get(a.getActivityId()).add(p.getStudentId())) {
                a.incrementRegistered();
            }
        }
    }

    public void registerClub(Club club) throws DuplicateIdException, SQLException {
        if (clubMap.containsKey(club.getClubId())) {
            throw new DuplicateIdException("Club ID already exists!");
        }
        clubDAO.saveClub(club);
        clubMap.put(club.getClubId(), club);
        System.out.println("Club registered successfully!");
    }

    public void enrollStudent(String studentId, String clubId)
            throws ClubNotFoundException, DuplicateEnrollmentException,
                   ClubFullException, SQLException {
        Club club = clubMap.get(clubId);
        if (club == null) {
            throw new ClubNotFoundException("Club not found!");
        }
        if (club.getMemberIds().contains(studentId)) {
            throw new DuplicateEnrollmentException("Student already enrolled in this club!");
        }
        if (club.getMemberIds().size() >= club.getMaxMembers()) {
            throw new ClubFullException("Club has reached maximum member limit!");
        }
        membershipDAO.saveMembership(studentId, clubId);   // save to MySQL first
        club.getMemberIds().add(studentId);                // then update memory
        System.out.println("Enrollment successful!");
    }

    public void createActivity(Activity a)
            throws ClubNotFoundException, DuplicateIdException, SQLException {
        if (!clubMap.containsKey(a.getClubId())) {
            throw new ClubNotFoundException("Club not found!");
        }
        if (activityMap.containsKey(a.getActivityId())) {
            throw new DuplicateIdException("Activity ID already exists!");
        }
        activityDAO.saveActivity(a);
        activityMap.put(a.getActivityId(), a);
        activities.add(a);
        participants.put(a.getActivityId(), new HashSet<>());
        System.out.println("Activity created successfully!");
    }

    public void registerForActivity(String studentId, String activityId)
            throws ActivityNotFoundException, DuplicateEnrollmentException,
                   ActivityFullException, SQLException {
        Activity a = activityMap.get(activityId);
        if (a == null) {
            throw new ActivityNotFoundException("Activity not found!");
        }
        if (participants.get(activityId).contains(studentId)) {
            throw new DuplicateEnrollmentException("Student already registered for this activity!");
        }
        if (a.getRegisteredCount() >= a.getMaxCapacity()) {
            throw new ActivityFullException("Activity seats are full!");
        }
        participationDAO.saveParticipation(activityId, studentId);
        participants.get(activityId).add(studentId);
        a.incrementRegistered();
        System.out.println("Registration successful!");
    }

    public void markAttendance(String activityId, String studentId)
            throws ActivityNotFoundException, SQLException {
        Activity a = activityMap.get(activityId);
        if (a == null) {
            throw new ActivityNotFoundException("Activity not found!");
        }
        if (!participants.get(activityId).contains(studentId)) {
            throw new ActivityNotFoundException("Student is not registered for this activity!");
        }
        participationDAO.markAttended(activityId, studentId);
        activityDAO.updateStatus(activityId, "COMPLETED");
        a.setStatus("COMPLETED");
        System.out.println("Attendance marked. Activity status: COMPLETED");
    }

    public void printReport() {
        System.out.println("--- CLUB ACTIVITY SUMMARY REPORT ---");
        for (Club c : clubMap.values()) {
            System.out.println(c.getClubId() + " " + c.getClubName() + " : "
                    + c.getMemberIds().size() + " member(s)");
        }
        long completedCount = activities.stream()
                .filter(a -> a.getStatus().equalsIgnoreCase("COMPLETED"))
                .count();
        System.out.println("Total Completed Activities: " + completedCount);
    }
}
