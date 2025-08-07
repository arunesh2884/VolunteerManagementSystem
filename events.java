


import java.util.Scanner;
import java.sql.*;

class event{
    String date;
    String eventName;
    String venue;
    String description;
    public Scanner scan = new Scanner(System.in);

    event(String date){
        this.date=date;
        System.out.println("enter the details of the event on "+ date);
        System.out.println("enter event name:");
        eventName= scan.nextLine();
        System.out.println("enter event venue:");
        venue= scan.nextLine();
        System.out.println("enter event details:");
        description=scan.nextLine();
        
    }

    /*
      @throws ClassNotFoundException
     */
}


public class events {
    public static void main(String[] args) throws Exception {
        event a= new event("2015-08-29");
    }
}
