import java.util.*;

public class TeamManager {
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
