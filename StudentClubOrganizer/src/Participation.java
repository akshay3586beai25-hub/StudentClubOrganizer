class Participation {
    private String activityId;
    private String studentId;
    private boolean attended;

    public Participation(String activityId, String studentId, boolean attended) {
        this.activityId = activityId;
        this.studentId = studentId;
        this.attended = attended;
    }

    public String getActivityId() { return activityId; }
    public String getStudentId() { return studentId; }
    public boolean isAttended() { return attended; }
}
