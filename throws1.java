class AgeChecker{

    public static void checkAge(int age) throws Exception{
        if(age < 18){
            throw new Exception("You must be 18 or older.");
        }

        System.out.println("Access granted.");
    }

}

public class throws1{
    public static void main(String[] args) {
        try{
            AgeChecker.checkAge(10);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}