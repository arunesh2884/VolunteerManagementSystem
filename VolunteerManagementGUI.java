import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

class VolunteerManagementGUI extends JFrame {

    private TeamManager teamManager;
    private JTextArea outputArea;

    public VolunteerManagementGUI() {
        teamManager = new TeamManager();
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Event Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);
        add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(1, 4));

        JButton createTeamButton = new JButton("Create Team");
        JButton addMemberButton = new JButton("Add Member");
        JButton displayTeamsButton = new JButton("Display Teams");
        JButton exitButton = new JButton("Exit");

        buttonPanel.add(createTeamButton);
        buttonPanel.add(addMemberButton);
        buttonPanel.add(displayTeamsButton);
        buttonPanel.add(exitButton);

        add(buttonPanel, BorderLayout.SOUTH);

        createTeamButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleCreateTeam();
            }
        });

        addMemberButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleAddMember();
            }
        });

        displayTeamsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleDisplayTeams();
            }
        });

        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleExit();
            }
        });

        setSize(500, 300);
        setLocationRelativeTo(null);
    }

   

    private void handleCreateTeam() 
    {
        String groupName = JOptionPane.showInputDialog(this, "Enter the group name:");
        if (groupName != null && !groupName.isEmpty()) {
            try {
                int groupID = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter the group ID:"));
                
                if (!(DatabaseManager.isUnique(groupID,"club","grp_id")))
                    {      
                        outputArea.append("Creating team: " + groupName + ", Group ID: " + groupID + "\n");
                        
                        teamManager.createTeam(groupName,groupID,5);
                        outputArea.append("Team created successfully.\n");
                        
                        DatabaseManager.createGroup(groupID, groupName);
                    }
                    else{
                    outputArea.append("pls enter unique club id\n");
                    return;
                    }


                
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid group ID. Please enter a valid integer.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            outputArea.append("Team creation canceled.\n");
        }
    }


    private void handleAddMember() {
        String name = JOptionPane.showInputDialog(this, "Enter member's name:");
        if (name != null && !name.isEmpty()) {
            try {
                int memID = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter member's ID:"));
                String registerNumber = JOptionPane.showInputDialog(this, "Enter member's register number:");
                String department = JOptionPane.showInputDialog(this, "Enter member's department:");
                int year = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter member's year:"));
                int groupID = Integer.parseInt(JOptionPane.showInputDialog(this, "Enter member's group ID:"));


                if (!(DatabaseManager.isUnique(memID,"members","mem_id")))
                    {      
                    // Implement logic for adding a member
                    outputArea.append("Adding member: " + name + ", Member ID: " + memID +
                    ", Register Number: " + registerNumber + ", Department: " + department +
                    ", Year: " + year + ", Group ID: " + groupID + "\n");

                    Member member = new Member(memID, name, registerNumber, department, year, groupID);
                    teamManager.addMemberToTeam(member);
                    DatabaseManager.insertMember(member);

                    outputArea.append("Member added successfully.\n");
                    
                }
                    else{
                    outputArea.append("Member ID already exist!!! Pls enter unique id:\n");
                    return;
                    }

              
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Invalid input. Please enter valid integers for ID, year, and group ID.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            outputArea.append("Member addition canceled.\n");
        }
    }




    private void handleDisplayTeams() {
        if (teamManager.teams.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No teams to display.", "Information", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        StringBuilder teamInfo = new StringBuilder("All Teams:\n");

        for (Team team : teamManager.teams.values()) {
            teamInfo.append(team.toString()).append("\n");
        }

        JOptionPane.showMessageDialog(this, teamInfo.toString(), "Teams Information", JOptionPane.INFORMATION_MESSAGE);
    }

    
    
    
    
    
    
    
    
    
    
    
    
    
    private void handleExit() {
        outputArea.append("Exiting program...\n");
        System.exit(0);
    }
    


     
    private void databaseConnection() {
        outputArea.append("trying to connect to the database...\n");

       
        try {
            DatabaseManager.getConnection();
        } catch (Exception e) {
            outputArea.append("Sorry Database not connected :(\n");
        }

        
        try {
            DatabaseManager.loadTeamsFromDatabase(teamManager);
            outputArea.append("\nsucessfully retrived all team details :)\n");
        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("unable to retrived all team details\n");
        }

        if (teamManager.teams.isEmpty()) {
            JOptionPane.showMessageDialog(this, "unable to retrived all team details.", "Information", JOptionPane.INFORMATION_MESSAGE);
            return;
        }


        
    }
    




    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VolunteerManagementGUI gui = new VolunteerManagementGUI();
            gui.setVisible(true);
            gui.databaseConnection();




        });
    }
}
