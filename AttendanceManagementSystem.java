package program9;

import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Scanner;

class RecordNotFoundException extends Exception {
    public RecordNotFoundException(String msg) { super(msg); }
}

class DuplicateRecordException extends Exception {
    public DuplicateRecordException(String msg) { super(msg); }
}

class InvalidAttendanceDataException extends Exception {
    public InvalidAttendanceDataException(String msg) { super(msg); }
}

class InvalidNameException extends Exception {
    public InvalidNameException(String msg) { super(msg); }
}

class AttendanceRecord {
    int personId;
    String personName, department;
    int totalSessions, attendedSessions;
    double minRequiredPercent;

    AttendanceRecord(int personId, String personName, String department,
                     int totalSessions, int attendedSessions, double minRequiredPercent) {
        this.personId = personId;
        this.personName = personName;
        this.department = department;
        this.totalSessions = totalSessions;
        this.attendedSessions = attendedSessions;
        this.minRequiredPercent = minRequiredPercent;
    }

    double getPercent() {
        return Math.round(((attendedSessions * 100.0) / totalSessions) * 10.0) / 10.0;
    }

    void display() {
        double pct = getPercent();
        String status = (pct < minRequiredPercent) ? "SHORTAGE WARNING" : "ELIGIBLE";
        System.out.println("ID: " + personId + " | " + personName + " [" + department + "]");
        System.out.println("Attendance: " + attendedSessions + "/" + totalSessions
                + " (" + pct + "%) | Limit: " + minRequiredPercent + "% | " + status);
        System.out.println("------------------------");
    }
}

public class AttendanceManagementSystem {

    static HashMap<Integer, AttendanceRecord> records = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    static void validateText(String val, String field) throws InvalidNameException {
        if (val.trim().isEmpty()) throw new InvalidNameException(field + " cannot be empty!");
        for (char ch : val.toCharArray()) {
            if (Character.isDigit(ch)) throw new InvalidNameException(field + " cannot contain numbers!");
        }
    }

    static void validateData(int total, int attended, double limit) throws InvalidAttendanceDataException {
        if (total <= 0) throw new InvalidAttendanceDataException("Total sessions must be greater than zero!");
        if (attended < 0 || attended > total)
            throw new InvalidAttendanceDataException("Attended sessions must be between 0 and " + total + "!");
        if (limit < 1 || limit > 100)
            throw new InvalidAttendanceDataException("Attendance limit must be between 1% and 100%!");
    }

    static void addRecord() throws RecordNotFoundException, DuplicateRecordException,
            InvalidAttendanceDataException, InvalidNameException {
        System.out.print("Enter Roll No/ Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (id <= 0) throw new RecordNotFoundException("ID must be greater than zero!");
        if (records.containsKey(id)) throw new DuplicateRecordException("ID already exists!");

        System.out.print("Enter Full Name: ");
        String name = sc.nextLine();
        validateText(name, "Full Name");

        System.out.print("Enter Department / Subject: ");
        String dept = sc.nextLine();
        validateText(dept, "Department / Subject");

        System.out.print("Enter Total Sessions Held: ");
        int total = sc.nextInt();

        System.out.print("Enter Sessions Attended: ");
        int attended = sc.nextInt();

        System.out.print("Enter Minimum Attendance Limit (%): ");
        double limit = sc.nextDouble();

        validateData(total, attended, limit);
        records.put(id, new AttendanceRecord(id, name, dept, total, attended, limit));
        System.out.println("Record added successfully!");
    }

    static void displayRecords() {
        if (records.isEmpty()) { System.out.println("No attendance records found!"); return; }
        for (AttendanceRecord r : records.values()) r.display();
    }

    static void searchRecord() throws RecordNotFoundException {
        System.out.print("Enter Roll / Employee ID: ");
        int id = sc.nextInt();
        if (!records.containsKey(id)) throw new RecordNotFoundException("Record not found!");
        records.get(id).display();
    }

    static void updateRecord() throws RecordNotFoundException,
            InvalidAttendanceDataException, InvalidNameException {
        System.out.print("Enter Roll / Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (!records.containsKey(id)) throw new RecordNotFoundException("Record not found!");
        AttendanceRecord r = records.get(id);

        System.out.print("Enter Updated Department / Subject: ");
        String dept = sc.nextLine();
        validateText(dept, "Department / Subject");

        System.out.print("Enter Updated Total Sessions: ");
        int total = sc.nextInt();

        System.out.print("Enter Updated Attended Sessions: ");
        int attended = sc.nextInt();

        System.out.print("Enter Updated Attendance Limit (%): ");
        double limit = sc.nextDouble();

        validateData(total, attended, limit);
        r.department = dept;
        r.totalSessions = total;
        r.attendedSessions = attended;
        r.minRequiredPercent = limit;
        System.out.println("Record updated successfully!");
    }

    static void deleteRecord() throws RecordNotFoundException {
        System.out.print("Enter Roll / Employee ID: ");
        int id = sc.nextInt();
        if (!records.containsKey(id)) throw new RecordNotFoundException("Record not found!");
        records.remove(id);
        System.out.println("Record deleted!");
    }

    static void searchByDepartment() {
        sc.nextLine();
        System.out.print("Enter Department / Subject: ");
        String dept = sc.nextLine();

        boolean found = false;
        for (AttendanceRecord r : records.values()) {
            if (r.department.equalsIgnoreCase(dept)) {
                r.display();
                found = true;
            }
        }
        if (!found) System.out.println("No records found for: " + dept);
    }

    public static void main(String[] args) {
        int choice = 0;
        do {
            try {
                System.out.println("\n===== ATTENDANCE MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Attendance Record");
                System.out.println("2. Display All Records");
                System.out.println("3. Search Record by ID");
                System.out.println("4. Update Dept, Attendance & Limit");
                System.out.println("5. Delete Record");
                System.out.println("6. Filter By Department / Subject");
                System.out.println("7. Exit");
                System.out.print("Enter Choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1: addRecord(); break;
                    case 2: displayRecords(); break;
                    case 3: searchRecord(); break;
                    case 4: updateRecord(); break;
                    case 5: deleteRecord(); break;
                    case 6: searchByDepartment(); break;
                    case 7: System.out.println("Thank you!"); break;
                    default: System.out.println("Invalid choice!");
                }
            } catch (RecordNotFoundException | DuplicateRecordException |
                     InvalidAttendanceDataException | InvalidNameException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (InputMismatchException e) {
                System.out.println("Please enter valid input!");
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                sc.nextLine();
            }
        } while (choice != 7);
        sc.close();
    }
}