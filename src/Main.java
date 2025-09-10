import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ATMOperationInterface oper = new ATMOperationClass();
        int atmNumber = 123;
        int atmPin = 1234;
        Scanner scan = new Scanner(System.in);
        System.out.println("==============================" +
                         "\n====Welcome to ATM Machine====" +
                         "\n==============================");
        System.out.print("Enter ATM Number: ");
        int atmNum = scan.nextInt();
        System.out.print("Enter ATM Pin: ");
        int atmPIN = scan.nextInt();
        if(atmNum == atmNumber && atmPIN == atmPin){
            while(true){
                System.out.println("1.View Balance\n" +
                                   "2.Withdraw Amount\n" +
                                   "3.Deposit Amount\n" +
                                   "4.View Mini Statement\n" +
                                   "5.Exit");
                System.out.print("Enter your choice: ");
                int choice = scan.nextInt();
                if(choice == 1){
                    oper.viewBalance();
                }
                else if(choice == 2){
                    System.out.print("Enter an amount to withdraw: ");
                    double withdrawAmount = scan.nextDouble();
                    oper.withdrawAmount(withdrawAmount);
                } else if (choice == 3) {
                    System.out.print("Enter an amount to deposit: ");
                    double depositAmount = scan.nextDouble();
                    oper.depositAmount(depositAmount);
                }
                else if (choice == 4) {
                     oper.operationList();
                }
                else if (choice == 5) {
                    System.out.println("Take your card!\nThanks for using ATM Machine!!!");
                    System.exit(0);
                }
                else{
                    System.out.println("Please enter the correct choice");
                }
            }
        }
    }
}