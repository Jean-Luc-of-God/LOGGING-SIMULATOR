package bankSystem.transactions;

import java.util.Scanner;

public class Deposit {
    Double deposit;

    public void setDeposit(Double deposit) {
        this.deposit = deposit;
    }

    public Double getDeposit() {
        return deposit;
    }

    public void deposit(){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the amount you want to deposit: ");
        deposit=sc.nextDouble();
    }
}
