class Membership {
    private String studentId;
    private String clubId;
    private String joinDate;
    private String status;

    public Membership(String studentId, String clubId, String joinDate, String status) {
        this.studentId = studentId;
        this.clubId = clubId;
        this.joinDate = joinDate;
        this.status = status;
    }

    public String getStudentId() { return studentId; }
    public String getClubId() { return clubId; }
    public String getJoinDate() { return joinDate; }
    public String getStatus() { return status; }
}
