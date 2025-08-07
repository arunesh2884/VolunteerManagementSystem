import java.util.*;

public class Team {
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
