

import java.sql.*;

public class DatabaseManager {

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
