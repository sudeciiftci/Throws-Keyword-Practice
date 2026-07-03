class LoginSystem{
    public static void checkPassword(String password) throws Exception{
        if(!password.equals("java123")){
            throw new Exception("Wrong password.");
        }
        System.out.println("Password is correct.");
    }

    public static void login(String password) throws Exception{
        checkPassword(password);
    }
}

public class throws3 {
    public static void main(String[] args) {
        try{
            LoginSystem.login("abc123");
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}