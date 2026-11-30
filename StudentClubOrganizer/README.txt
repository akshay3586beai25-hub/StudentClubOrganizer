STUDENT CLUB ACTIVITY ORGANIZER (JAVA-P064)

Setup
1. Install MySQL and run schema.sql (creates the club_organizer database and 5 tables).
2. Download the MySQL Connector/J jar (e.g. mysql-connector-j-8.x.jar).
3. Database login used by the program: user = root, password = root@1234
   (change USER and PASSWORD in src/DBConnection.java if your MySQL login is different).

Compile
   mkdir out
   javac -d out src/*.java

Run
   Windows:      java -cp "out;mysql-connector-j-8.x.jar" Main
   Linux / Mac:  java -cp "out:mysql-connector-j-8.x.jar" Main
