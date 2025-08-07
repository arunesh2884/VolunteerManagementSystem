

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import javax.lang.model.util.ElementScanner14;

//import com.mysql.cj.protocol.Resultset;

class Member {

    String name;
    int mem_id;
    String registerNumber;
    String department;
    int year;
    int groupID;
    
    

    public Member(int mem_id,String name, String registerNumber, String department, int year ,int grpID) {
        this.name = name;
        this.mem_id = mem_id;
        this.registerNumber = registerNumber;
        this.department = department;
        this.year = year;
        this.groupID=grpID;
    }

    @Override
    public String toString() {
        return "Name: " + name + ", Register Number: " + registerNumber +
                ", Department: " + department + ", Year: " + year +
                ", Group Name: " ;
    }
}

class Team {
    int groupID;
    String groupName;
    List<Member> members;

    public Team(String groupName,int groupID) {
        this. groupID= groupID;
        this.groupName = groupName;
        this.members = new ArrayList<>();
    }

    public String getGroupName() {
        return groupName;
    }
    public void addMember(Member member) {
        members.add(member);
    }

    @Override
    public String toString() {
        StringBuilder teamInfo = new StringBuilder("Group Name: " + groupName + "\nMembers:\n");
        for (Member member : members) {
            teamInfo.append(member.toString()).append("\n");
        }
        return teamInfo.toString();
    }
}

class TeamManager {
    public Map<Integer, Team> teams;

    public TeamManager() {
        this.teams = new HashMap<>();
    }

    public void createTeam(String groupName , int groupID,int x) {
        Team team = new Team(groupName, groupID);
        teams.put(groupID, team);
    }
    
    public void addMemberToTeam(Member member) {
        Team team = teams.get(member.groupID);
        if (team != null) {
            team.addMember(member);
        } else {
            System.out.println("Group does not exist. Please create the group first.");
        }
    }

    public void displayTeams() {
        System.out.println("All Teams:");
        
        for (Team team : teams.values()) {
            System.out.println(team.toString());
        }
    }
}

// ... (previous code)

class DatabaseManager {

    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/arun";
    private static final String USERNAME = "arun";
    private static final String PASSWORD = "1234";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("connected to database :) ");
        } catch (ClassNotFoundException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

       
        return DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD);
    }


    public static void loadTeamsFromDatabase(TeamManager teamManager) throws SQLException 
    {
        try (Connection connection = DatabaseManager.getConnection();
             Statement statement = connection.createStatement()) {

            ResultSet resultSet = statement.executeQuery("SELECT grp_id, grp_Name FROM team");

            while (resultSet.next()) {
                int groupID = resultSet.getInt("grp_id");
                String groupName = resultSet.getString("grp_Name");
                teamManager.createTeam(groupName, groupID, 12);
                
            }

            resultSet = statement.executeQuery("SELECT * FROM members");
            while (resultSet.next()) {
                int mem_id = resultSet.getInt("mem_id");
                String name = resultSet.getString("name");
                String registerNumber = resultSet.getString("register_Number");
                String department = resultSet.getString("department");
                int year = resultSet.getInt("year");
                int grpID = resultSet.getInt("grp_id");

                Member member = new Member(mem_id,name,registerNumber, department, year ,grpID) ;
                teamManager.addMemberToTeam(member);                
            }


    }


    }

    public static void insertMember(Member member) {
        String sql = "INSERT INTO members  (mem_id,register_number,name,department,year,grp_id) VALUES (?, ?, ?, ?, ?,?)";

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, member.mem_id);
            preparedStatement.setString(2, member.registerNumber);
            preparedStatement.setString(3, member.name);
            preparedStatement.setString(4, member.department);
            preparedStatement.setInt(5, member.year);
            preparedStatement.setInt(6, member.groupID);


            preparedStatement.executeUpdate();
            System.out.println("Member added to the database.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public static void createGroup(int groupId, String groupName) {
        String sql = "INSERT INTO team (grp_id, grp_Name) VALUES (?, ?)";

        try (Connection connection = getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, groupId);
            preparedStatement.setString(2, groupName);

            preparedStatement.executeUpdate();
            System.out.println("Group created and added to the database.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
}





public static boolean isUnique(int Id,String table,String field)
{
    String sql = "Select count(*) from "+table+" where "+field+"=?";
   // String name="not in any club";
    try (Connection connection = getConnection();
         PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
        preparedStatement.setInt(1, Id);
        ResultSet resultSet = preparedStatement.executeQuery();
        
        if (resultSet.next()){
            int count = resultSet.getInt(1);
            System.out.println(count);
            return count >0;
        }
    } catch (SQLException e) {
        e.printStackTrace();
        System.out.println("create team first");
    }
    return false;
}

public static String getGroupName(int groupID)
{
    String sql = "Select grp_Name from team where grp_id=?";
    String name="not in any team";
    try (Connection connection = getConnection();
         PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
        preparedStatement.setInt(1, groupID);
        ResultSet resultSet = preparedStatement.executeQuery();
        
        name = resultSet.getString("Grp_Name");
    } catch (SQLException e) {
        e.printStackTrace();
        System.out.println("create team first");
    }
    return name;

}





public static ResultSet getClubs()
{
    String sql = "Select * from team";
    ResultSet resultSet= null ;
    try (Connection connection = getConnection();
         PreparedStatement preparedStatement = connection.prepareStatement(sql)) {            
        
        resultSet = preparedStatement.executeQuery();
        
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return resultSet;

}


static void addevent(event a) throws ClassNotFoundException{
       
  
   try {
       Class.forName("com.mysql.cj.jdbc.Driver");
       Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/arun", "arun", "1234") ;
       PreparedStatement query=  con.prepareStatement("insert into events values (?,?,?,?)");
       query.setString(1,a.date);
       query.setString(2, a.eventName);
       query.setString(3, a.venue);
       query.setString(4, a.description);
       query.executeUpdate();
       query.close();
   } catch (SQLException e) {
       
       System.out.println("query invalid");
       e.printStackTrace();;
   }
}




}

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

