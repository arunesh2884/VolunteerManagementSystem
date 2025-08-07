import java.sql.*;
import java.util.*;

public class VolunteerManagementSystem2 {

       

    public static void main(String[] args) throws ClassNotFoundException {
        TeamManager teamManager = new TeamManager();
        Scanner scanner = new Scanner(System.in);
        try {
            DatabaseManager.getConnection();
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println("sorry :(");
        }

        try {
            DatabaseManager.loadTeamsFromDatabase(teamManager);
            System.out.println("sucessfully retrived all team details :)");
        } catch (SQLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            System.out.println("unable to retrived all team details");
        }

        while (true) {
            
            System.out.println("\n1. Create Team\n2. Add Member\n3. Display Teams\n4. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    
                    
                    System.out.print("Enter the group name: ");
                    String groupName = scanner.next();

                    System.out.print("Enter group id: ");
                    int groupID = scanner.nextInt();

                    
                     //ResultSet clubs=DatabaseManager.getClubs();
                    if (!(DatabaseManager.isUnique(groupID,"team","grp_id")))
                    {      
                        teamManager.createTeam(groupName,groupID,5);
                        DatabaseManager.createGroup(groupID, groupName);
                    }
                    else{
                    System.out.println("pls enter unique club id");
                    }

                    break;

                case 2:
                    System.out.print("Enter member details - Name: ");
                    String name = scanner.next();
                    System.out.print("member id: ");
                    int mem_id = scanner.nextInt();
                    System.out.print("Register Number: ");
                    String registerNumber = scanner.next();
                    System.out.print("Department: ");
                    String department = scanner.next();
                    System.out.print("Year: ");
                    int year = scanner.nextInt();
                    System.out.print("Group id: ");
                    int grpID = scanner.nextInt();
                    Member member = new Member(mem_id,name,registerNumber, department, year ,grpID) ;
                    teamManager.addMemberToTeam(member);
                    DatabaseManager.insertMember(member); // Add member to the database
                    break;

                case 3:
                    teamManager.displayTeams();
                    break;
                case 4:
                    System.out.println("Exiting program. Goodbye!");
                    System.exit(0);
                    break;
                case 5:
                    System.out.print("Event date: ");
                    String date = scanner.next();
                    event x= new event(date);
                    DatabaseManager.addevent(x);
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a valid option.");
            }
        }
    }
}

