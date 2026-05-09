package dto;

public final class Constants {
    private Constants() {
    }

    public static final String INSERT_STUDENT = "INSERT INTO student (name, age, roll, std) VALUES (?, ?, ?, ?)";

    public static final String GET_STUDENT = "SELECT * FROM student WHERE roll = ?";

    public static final String REMOVE_STUDENT = "DELETE FROM student WHERE roll = ?";

    public static final String UPDATE_STUDENT = "UPDATE student SET name = ?, age = ?, std = ? WHERE roll = ?";

}
