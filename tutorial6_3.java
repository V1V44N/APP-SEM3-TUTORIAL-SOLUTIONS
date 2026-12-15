import java.util.Scanner;

interface basicsecurity{
    void setpw();
    void login();
    void logout();
};

interface advancedsecurity extends basicsecurity{
    void facerecog();
    void fingerprint();
};

class bankingapplication implements advancedsecurity{
    boolean login= false;
    String pw;
    
    public void setpw(){
        System.out.print("enter pasword:");
        Scanner sc=new Scanner(System.in);
        pw= sc.nextLine();
    }
    public void login(){
        System.out.print("enter pasword:");
        Scanner sc=new Scanner(System.in);
        String n= sc.nextLine();
        if (n.equals(pw)){
            System.out.println("login successfull");
            login=true;
        }
        else{
            System.out.println("login failed");
        }
    }
    public void logout(){
    login= false;
    }
    public void facerecog(){
        System.out.println("face recognition successfull");
        login=true;
    }
    public void fingerprint(){
        System.out.println("fingerprint matched successfully");
        login=true;
    }
    
};

public class tutorial6_3 {
    public static void main(){
        bankingapplication icici= new bankingapplication();
        icici.setpw();
        icici.login();
        icici.logout();
        icici.facerecog();
        icici.logout();
        icici.fingerprint();
        icici.logout();
        
    }
}
