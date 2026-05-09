package dto;

import java.sql.ResultSet;
import java.sql.SQLException;
import db.JdbcConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import util.ConsoleInput;


public class Student implements IDbOperation<Student> {

    private String name;
    private int age;
    private int roll;
    private String std;
    Connection con = JdbcConnection.getConnection();

    public Student() {};

    public Student(String name, int age, int roll, String std) {
        this.roll = roll;
        this.name = name;
        this.age = age;
        this.std = std;
    }

    public Student(ResultSet rs) throws SQLException {
        this.roll = rs.getInt(1);
        this.name = rs.getString(2);
        this.age = rs.getInt(3);
        this.std = rs.getString(4);
    }

    public void StudentEntry() {
        System.out.print("Enter student record \n");
        this.roll = ConsoleInput.readInt("Enter your roll (Can't be changed later): ");
        this.name = ConsoleInput.readLine("Enter your name: ");
        this.age = ConsoleInput.readInt("Enter your age: ");
        this.std = ConsoleInput.readLine("Enter your section: ");
    }

    @Override
    public String toString() {
        return String.format("Name: %s, Age: %d, Roll: %d, Std: %s", name, age, roll, std);
    }

    @Override
    public String create(Student student) {
        String query = Constants.INSERT_STUDENT;
        try {
            try (PreparedStatement ps = con.prepareStatement(query)) {
                ps.setString(1, student.name);
                ps.setInt(2, student.age);
                ps.setInt(3, student.roll);
                ps.setString(4, student.std);

                int rowsEffected = ps.executeUpdate();
                return "Student Created Sucessfully - " + rowsEffected;
            }
        } catch (SQLException e) {
            System.out.println(e);
            return "Error in execution";
        }
    }

    @Override
    public Student get() {
        String query = Constants.GET_STUDENT;
        int myRoll = ConsoleInput.readInt("Enter your roll: ");
        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, myRoll);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Student(rs);
                }
                return new Student();
            }
        } catch (SQLException e) {
            System.out.println(e);
            return new Student();
        }
    }

    @Override
    public void remove() {
        String query = Constants.REMOVE_STUDENT;
        int myRoll = ConsoleInput.readInt("Enter roll to be removed: ");
        try (PreparedStatement ps = con.prepareStatement(query)) {
            ps.setInt(1, myRoll);
            int rowsAffected = ps.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Student record removed (" + rowsAffected + ").");
            } else {
                System.out.println("No record found for roll " + myRoll + ".");
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    @Override
    public String update(Student student) {
        String query = Constants.UPDATE_STUDENT;
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, student.name);
            ps.setInt(2, student.age);
            ps.setString(3, student.std);
            ps.setInt(4, student.roll);
            
            int rowsEffected = ps.executeUpdate();
            return "Student Record Updated Sucessfully - "+ rowsEffected;
        } catch (SQLException e) {
            System.out.println(e);
            return "Error in execution";
        }
    }
}
