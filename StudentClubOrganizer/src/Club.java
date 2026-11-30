import java.util.HashSet;
import java.util.Set;

class Club {
    private String clubId;
    private String clubName;
    private String category;
    private String facultyCoordinator;
    private int maxMembers;
    private Set<String> memberIds = new HashSet<>();   // enrolled student IDs

    public Club(String id, String name, String category, String coordinator, int limit) {
        this.clubId = id;
        this.clubName = name;
        this.category = category;
        this.facultyCoordinator = coordinator;
        this.maxMembers = limit;
    }

    public String getClubId() { return clubId; }
    public String getClubName() { return clubName; }
    public String getCategory() { return category; }
    public String getFacultyCoordinator() { return facultyCoordinator; }
    public int getMaxMembers() { return maxMembers; }
    public Set<String> getMemberIds() { return memberIds; }
}
