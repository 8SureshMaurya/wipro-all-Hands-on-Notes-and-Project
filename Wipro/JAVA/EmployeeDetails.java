import java.util.Scanner;

public class EmployeeDetails {
    public static void main(String[] args) {
        String[] joinDate = {"01/04/2009", "23/08/2012", "12/11/2008", "29/01/2013", "16/07/2005", "1/1/2000", "12/06/2006"};
        int[] basic = {20000, 30000, 10000, 12000, 50000, 23000, 29000};
        int[] hra = {8000, 12000, 8000, 6000, 20000, 9000, 12000};
        String[] designationCode = {"e", "C", "k", "", "m", "e", "C"};
        String[] department = {"R&D", "PM", "Acct", "Front Desk", "Engg", "Manufacturing", "PM"};
        String[] empName = {"Ashish", "Sushma", "Rahul", "Chahat", "Ranjan", "Suman", "Tanmay"};
        int[] empNo = {1001, 1002, 1003, 1004, 1005, 1006, 1007};
        int[] da = {20000, 32000, 12000, 0, 40000, 20000, 15000};
        int[] it = {3000, 9000, 1000, 2000, 0, 0, 10000};

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter employee id: ");
        int id = sc.nextInt();
        boolean found = false;

        for (int i = 0; i < empNo.length; i++) {
            if (empNo[i] == id) {
                found = true;
                int salary = basic[i] + hra[i] + da[getDesignationIndex(designationCode[i])] - it[i];
                String designation = getDesignation(designationCode[i]);
                System.out.println("Emp No: " + empNo[i]);
                System.out.println("Emp Name: " + empName[i]);
                System.out.println("Department: " + department[i]);
                System.out.println("Designation: " + designation);
                System.out.println("Salary: " + salary);
                break;
            }
        }

        if (!found) {
            System.out.println("There is no employee with empid: " + id);
        }
    }

    private static String getDesignation(String code) {
        switch (code) {
            case "e":
                return "Engineer";
            case "C":
                return "Consultant";
            case "k":
                return "Clerk";
            case "":
                return "Receptionist";
            case "m":
                return "Manager";
            default:
                return "";
        }
    }

    private static int getDesignationIndex(String code) {
        switch (code) {
            case "e":
                return 0;
            case "C":
                return 1;
            case "k":
                return 2;
            case "":
                return 3;
            case "m":
                return 4;
            default:
                return -1;
        }
    }
}
