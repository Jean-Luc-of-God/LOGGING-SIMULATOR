package bankSystem.main;

import bankSystem.dataModel.AccountInfo;
import bankSystem.validation.Validate;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // THE CONTENT MENU

        System.out.println("Welcome to Jean Luc Bank Trust");
        System.out.println("--------------------------------");
        System.out.println("1. Create Customer");
        System.out.println("2. Create Account");
        System.out.println("3. Deposit");
        System.out.println("4. Withdraw");
        System.out.println("5. Transfer");
        System.out.println("6. View Accounts");
        System.out.println("7. View Transactions");
        System.out.println("0. Exit ");

        Scanner sc=new Scanner(System.in);
        LocalDateTime date = LocalDateTime.now();
        AccountInfo info=new AccountInfo(0,0,"",date,"");
        Validate val=new Validate();
        info.createAccount();
        System.out.println("Do you want to see the information of the account you just created(YES/NO): ");
        String answer=sc.nextLine();
        val.setValidateString(answer);
        info.seeInfoOfCreatedAccount();



    }
}