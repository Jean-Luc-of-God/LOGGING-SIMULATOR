package bankSystem.validation;

import java.util.Scanner;

public class Validate {
    String validate;
    Scanner sc=new Scanner(System.in);

    // ------------A function to validate places where we need a yes or no answer!-------------
    //==========================================================================================

    public void setValidateString(String answer){
        int counter =0;

        do {
            if(!answer.equalsIgnoreCase("YES")&&!answer.equalsIgnoreCase("NO")){
                counter++;
                if(counter>=3){
                    System.out.println("You have exceeded the allowed number of trials, which is 3 times! Return in 15 minutes....");
                }
                System.out.print("Invalid choice, Enter either a Yes or No: ");
                answer=sc.nextLine();


            }
            else if(answer.equalsIgnoreCase("no")){
                System.out.println("Thank you for creating an account!");
            }
            else{

            }
        }while(!answer.equalsIgnoreCase("YES")&&!answer.equalsIgnoreCase("NO"));

    }
    //====================================================================================================





}

