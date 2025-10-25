package login;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        /*LocalDate date=LocalDate.now();
        DateTimeFormatter fromat=DateTimeFormatter.ofPattern("MMM-dd-yyyy");
        System.out.println("Today "+date.format(fromat));*/


        //Variable declaration
        String jdbUrl="jdbc:mysql://localhost:3306/logindb";
        String dbName="JeanLucJava";
        String dbPasword="{Password}";//Make sure to change your password here accordingly to your own mysql password.

        System.out.println("BANK OF RULI ");
        System.out.println("------------------");
        System.out.print("Do you have an account?(Yes/no): ");
        String answer=sc.nextLine();
        int counter=0;
        do{
            counter++;
            if(!answer.equalsIgnoreCase("YES") && !answer.equalsIgnoreCase("NO")){
                System.out.print("Wrong choice! (Answer must be a yes or no only): ");
                answer=sc.nextLine();
            }
            if(counter>=3){
                System.out.println("You have exceeded three trial times, You have to wait for 15 minutes!");
            }
            //LOGGING IN A USUAL USER
            if(answer.equalsIgnoreCase("YES")){

                try {
                    Connection con= DriverManager.getConnection(jdbUrl,dbName,dbPasword);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                System.out.println("You chose (YES) Now the true condition goes here! ");
                System.out.println("------------------------");
                System.out.print("\uD83D\uDC64Enter the username: ");
                String userName=sc.nextLine();
                System.out.print("\uD83D\uDD12Enter the password: ");
                String passWord=sc.nextLine();
            }

            else {
                registerNewUser();
            }//REGISTERING A NEW USER






        }while(!answer.equalsIgnoreCase("YES") && !answer.equalsIgnoreCase("NO") && counter<3);


        // I learnt today 04/10/2025 at 01:04am that for us
        // to write this logic in a way that works: You have to use the inverse of the counter.
        //That's to say, you make the counter condition in  while() use counter< number so that as
        //long as that number hasn't yet reached, it may keep prompting the user.
        // But for the condition checker if(),
        // Use counter >3 Because now you are trying to restrict how many times a user can input info


    }

    public static void registerNewUser() {

            Scanner sc=new Scanner(System.in);
            System.out.println("REGISTER A NEW USER!");
            System.out.println("=========================================");
            System.out.println("Register your self!");
            System.out.println("------------------------------------------------------");
            System.out.print("Enter a unique Id: ");
            int id=sc.nextInt();
            sc.nextLine();
            System.out.print("\uD83D\uDC64Enter your username: ");
            String newUserName=sc.nextLine();
            System.out.print("Enter your email: ");
            String email=sc.nextLine();
            System.out.print("\uD83D\uDD12Enter your password: ");
            String newUserPassword=sc.nextLine();
            System.out.print("Re-enter your password: ");
            String confirmPassword=sc.nextLine();
        Jdbc_Variables jd=new Jdbc_Variables();
            do {
                if(!newUserPassword.equals(confirmPassword)){
                System.out.println("Your passwords do not match❌");
                System.out.print("Re-enter your password: ");
                confirmPassword=sc.nextLine();}


               else{
                    try {
                        Connection con=DriverManager.getConnection(jd.jdbUrl,jd.dbName, jd.dbPasword);
                        String sql="INSERT INTO Users (UserId,UserName,Password,Email) VALUES (?,?,?,?)";
                        PreparedStatement ps=con.prepareStatement(sql);
                        ps.setInt(1,id);
                        ps.setString(2,newUserName);
                        ps.setString(3,newUserPassword);
                        ps.setString(4,email);
                        int rowsAffected=ps.executeUpdate();
                        if(rowsAffected>0){
                            System.out.println("✔\uFE0F Data saved sucessfully!");
                        }
                        else {
                            System.out.println("❌Data did not successfully save!");
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    System.out.println("✔\uFE0FAccount logged in successfully!");
                    System.out.println("------------------------------------------------------");}





            }while (!newUserPassword.equals(confirmPassword));

        }

    }


