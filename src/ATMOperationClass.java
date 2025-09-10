import java.util.HashMap;
import java.util.Map;

public class ATMOperationClass implements ATMOperationInterface {
    Map<Double, String> operationList = new HashMap<>();
    ATM atm = new ATM();
    @Override
    public void viewBalance() {
        System.out.println("Available Balance is: " + atm.getBalance());
    }
    @Override
    public void withdrawAmount(double withdrawAmount) {
        if(atm.getBalance() >= withdrawAmount){
            operationList.put(withdrawAmount, "withdrawn");
            System.out.println(withdrawAmount + "withdrawn from balance\nTake your cash!");
            atm.setBalance(atm.getBalance() - withdrawAmount);
            viewBalance();
        }
        else{
            System.out.println("Not enough cash!");
        }
    }
    @Override
    public void depositAmount(double depositAmount) {
        operationList.put(depositAmount, "deposited");
        System.out.println(depositAmount + " added to the balance");
        atm.setBalance(atm.getBalance() + depositAmount);
        viewBalance();
    }
    @Override
    public void operationList() {
    for(Map.Entry<Double, String> mp: operationList.entrySet()){
        System.out.println(mp.getKey() + " " + mp.getValue());
    }
    }
}
