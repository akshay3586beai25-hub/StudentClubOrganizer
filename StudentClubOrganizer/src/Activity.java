class Activity {
    private String activityId;
    private String clubId;
    private String title;
    private String scheduleDate;      // format: yyyy-MM-dd
    private String venue;
    private int maxCapacity;
    private int registeredCount;
    private String status;            // SCHEDULED or COMPLETED

    public Activity(String id, String clubId, String title, String date,
                    String venue, int capacity, String status) {
        this.activityId = id;
        this.clubId = clubId;
        this.title = title;
        this.scheduleDate = date;
        this.venue = venue;
        this.maxCapacity = capacity;
        this.status = status;
    }

    public String getActivityId() { return activityId; }
    public String getClubId() { return clubId; }
    public String getTitle() { return title; }
    public String getScheduleDate() { return scheduleDate; }
    public String getVenue() { return venue; }
    public int getMaxCapacity() { return maxCapacity; }
    public int getRegisteredCount() { return registeredCount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public void incrementRegistered() { registeredCount++; }
}
