
public class Member {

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
