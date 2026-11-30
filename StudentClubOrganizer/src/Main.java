import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ClubService service;
        try (Connection test = DBConnection.getConnection()) {
            System.out.println("Database connected successfully");
            service = new ClubService(new ClubDAOImpl(), new ActivityDAOImpl(),
                                      new MembershipDAOImpl(), new ParticipationDAOImpl());
        } catch (SQLException e) {
            System.out.println("Could not connect to database: " + e.getMessage());
            return;
        }

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== STUDENT CLUB ACTIVITY ORGANIZER (JAVA-P064) =====");
            System.out.println("1. Register Club");
            System.out.println("2. Enroll Student in Club");
            System.out.println("3. Create Activity");
            System.out.println("4. Register for Activity");
            System.out.println("5. Mark Attendance & Completion");
            System.out.println("6. View Reports");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            String choice = sc.nextLine().trim();

            try {
                switch (choice) {
                    case "1":
                        String clubId = ask(sc, "Enter Club ID: ");
                        String clubName = ask(sc, "Enter Club Name: ");
                        String category = ask(sc, "Enter Category: ");
                        String coordinator = ask(sc, "Enter Faculty Coordinator: ");
                        int limit = Integer.parseInt(ask(sc, "Enter Max Members: "));
                        service.registerClub(new Club(clubId, clubName, category, coordinator, limit));
                        break;
                    case "2":
                        String sid = ask(sc, "Enter Student ID: ");
                        String cid = ask(sc, "Enter Club ID: ");
                        service.enrollStudent(sid, cid);
                        break;
                    case "3":
                        String aid = ask(sc, "Enter Activity ID: ");
                        String acid = ask(sc, "Enter Club ID: ");
                        String title = ask(sc, "Enter Title: ");
                        String date = ask(sc, "Enter Date (yyyy-MM-dd): ");
                        String venue = ask(sc, "Enter Venue: ");
                        int cap = Integer.parseInt(ask(sc, "Enter Seat Capacity: "));
                        java.sql.Date.valueOf(date);   // checks the date format
                        service.createActivity(new Activity(aid, acid, title, date, venue, cap, "SCHEDULED"));
                        break;
                    case "4":
                        String rsid = ask(sc, "Enter Student ID: ");
                        String raid = ask(sc, "Enter Activity ID: ");
                        service.registerForActivity(rsid, raid);
                        break;
                    case "5":
                        String maid = ask(sc, "Enter Activity ID: ");
                        String msid = ask(sc, "Enter Student ID: ");
                        service.markAttendance(maid, msid);
                        break;
                    case "6":
                        service.printReport();
                        break;
                    case "7":
                        System.out.println("Goodbye!");
                        return;
                    default:
                        System.out.println("Invalid choice. Please enter 1-7.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Operation Failed: Please enter a valid number.");
            } catch (IllegalArgumentException e) {
                System.out.println("Operation Failed: Date must be in yyyy-MM-dd format.");
            } catch (ClubNotFoundException | ActivityNotFoundException | DuplicateEnrollmentException
                     | DuplicateIdException | ClubFullException | ActivityFullException e) {
                System.out.println("Operation Failed: " + e.getMessage());
            } catch (SQLException e) {
                System.out.println("Database Error: " + e.getMessage());
            }
        }
    }

    private static String ask(Scanner sc, String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }
}
