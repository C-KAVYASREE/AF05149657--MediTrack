import java.sql.*;
import java.util.Scanner;

public class MediTrack {

    static final String URL = "jdbc:mysql://localhost:3306/meditrack";
    static final String USER = "root";
    static final String PASS = "kavya"; // change if needed

    static Connection con;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        try {
            // ✅ Load JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // ✅ Connect DB
            con = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("✅ Connected to MediTrack Database!");

            int choice;

            do {
                System.out.println("\n--- MediTrack Menu ---");
                System.out.println("1. Add Patient");
                System.out.println("2. View Patients");
                System.out.println("3. Update Patient");
                System.out.println("4. Delete Patient");
                System.out.println("5. Search Patient");
                System.out.println("6. Exit");
                System.out.print("Enter choice: ");

                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1: addPatient(); break;
                    case 2: viewPatients(); break;
                    case 3: updatePatient(); break;
                    case 4: deletePatient(); break;
                    case 5: searchPatient(); break;
                    case 6: System.out.println("Exiting..."); break;
                    default: System.out.println("Invalid choice!");
                }

            } while (choice != 6);

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // 🔹 Add Patient
    static void addPatient() {
        try {
            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Age: ");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.print("Gender: ");
            String gender = sc.nextLine();

            System.out.print("Disease: ");
            String disease = sc.nextLine();

            System.out.print("Doctor: ");
            String doctor = sc.nextLine();

            System.out.print("Admit Date (YYYY-MM-DD): ");
            String date = sc.nextLine();

            String query = "INSERT INTO patient(name, age, gender, disease, doctor, admit_date) VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, gender);
            ps.setString(4, disease);
            ps.setString(5, doctor);
            ps.setDate(6, Date.valueOf(date));

            ps.executeUpdate();
            System.out.println("✅ Patient Added!");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // 🔹 View Patients
    static void viewPatients() {
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM patient");

            boolean found = false;

            System.out.println("\n--- Patient Records ---");
            while (rs.next()) {
                found = true;
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getInt("age") + " | " +
                    rs.getString("gender") + " | " +
                    rs.getString("disease") + " | " +
                    rs.getString("doctor") + " | " +
                    rs.getDate("admit_date")
                );
            }

            if (!found) {
                System.out.println("No records found!");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // 🔹 Update Patient
    static void updatePatient() {
        try {
            System.out.print("Enter ID to update: ");
            int id = sc.nextInt();

            System.out.print("New Disease: ");
            sc.nextLine();
            String disease = sc.nextLine();

            String query = "UPDATE patient SET disease=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, disease);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("✅ Record Updated!");
            else
                System.out.println("❌ Record Not Found!");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // 🔹 Delete Patient
    static void deletePatient() {
        try {
            System.out.print("Enter ID to delete: ");
            int id = sc.nextInt();
            sc.nextLine();

            String query = "DELETE FROM patient WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("✅ Patient Deleted!");
            else
                System.out.println("❌ Record Not Found!");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // 🔹 Search Patient
    static void searchPatient() {
        try {
            System.out.print("Enter Patient Name: ");
            String name = sc.nextLine();

            String query = "SELECT * FROM patient WHERE name=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, name);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("disease")
                );
            }

            if (!found) {
                System.out.println("No patient found!");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}