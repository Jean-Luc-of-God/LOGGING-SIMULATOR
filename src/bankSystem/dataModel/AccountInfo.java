package bankSystem.dataModel;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Scanner;

public class AccountInfo {
    private int accountId;
    private double amount;
    private String accountType;
    private LocalDateTime createdAt;
    private String accountStatus;

    public int getAccountId() {
        return accountId;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = LocalDateTime.now();
    }

    public String getAccountStatus() {
        return accountStatus;
    }

    public void setAccountStatus(String accountStatus) {
        this.accountStatus = accountStatus;
    }

    public AccountInfo(int accountId, double amount, String accountType, LocalDateTime createdAt, String accountStatus) {
        this.accountId = accountId;
        this.amount = amount;
        this.accountType = accountType;
        this.createdAt = createdAt;
        this.accountStatus = accountStatus;
    }

    public void createAccount(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Please enter the following account information!");
        System.out.println("------------------------------------------------");
        System.out.print("1.Enter your unique account id: ");
        accountId= sc.nextInt();
        sc.nextLine();
        System.out.print("2.Enter your account type: ");
        accountType=sc.nextLine();
        System.out.print("3. Enter the amount you want to deposit: ");
        amount=sc.nextDouble();
        LocalDate createdAtDate =LocalDate.now();



    }

    public void seeInfoOfCreatedAccount(){
        System.out.println("-------------------------------------------------");
        System.out.println();
        System.out.println("Account Information! ");
        System.out.println("1. Account Id: "+accountId);
        System.out.println("2. Account Type: "+accountType);
        System.out.println("3. Account creation date: "+createdAt);
        System.out.println("Account status: Active ");

    }


}
