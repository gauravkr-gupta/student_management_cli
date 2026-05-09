import dto.Student;
import util.ConsoleInput;

public class Operation {

    public static void SelectOperation() {
        while (true) {
            System.out.println("\n Select from below options to continue or 5 to exit\n");
            System.out.print("1 -> New Registeration ");
            System.out.print("2 -> Get Student Information ");
            System.out.print("3 -> Delete Record ");
            System.out.print("4 -> Update Student based on roll number ");
            System.out.print("5 -> Exit \n");
            
            int option = ConsoleInput.readInt("Enter option: ");

            if (option == 5) {
                System.out.println("\nExited\n");
                return;
            }
            Operation.ExecuteOperation(option);
        }

    }

    private static void ExecuteOperation(int option) {
        switch (option) {
            case 1:
                Student s = new Student();
                s.StudentEntry();
                System.out.println(s.create(s));
                System.out.println(s.toString());
                break;

            case 2:
                Student st = new Student();
                Student sGStudent = st.get();
                System.out.println("\n Result \n");
                System.out.println(sGStudent.toString());
                break;

            case 3:
                Student str = new Student();
                str.remove();
                break;

            case 4:
                Student stup = new Student();
                stup.StudentEntry();
                System.out.println(stup.update(stup));
                break;

            default:
                System.out.println("Invalid option. Try again.");
                break;
        }

    }
}
