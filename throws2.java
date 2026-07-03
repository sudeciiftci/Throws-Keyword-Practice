class Atm{
    public static void withdraw(double balance, double amount) throws Exception{
        if(amount <= 0){
            throw new Exception("Invalid amount.");
        }
        if(amount > balance){
            throw new Exception("Insufficient balance.");
        }
        System.out.println("Withdraw successfully.");
    }
}


public class throws2 {
    public static void main(String[] args) {
        try{
            Atm.withdraw(1000,1500);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}
