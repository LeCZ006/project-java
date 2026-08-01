import java.util.Scanner;
public class assgQ1 {

    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);
        String password;
        System.out.print("Enter Password: ");
        password = kb.nextLine();
        
        //created obj to call method
        assgQ1 obj1= new assgQ1();
        obj1.checkPassword(password);// call method to check length
        obj1.checkPassword(password,0);// call method to check digits
        
    }
    public void checkPassword(String pass){
        //checking for password length
        if(pass.length()< 8){
            System.out.print("Password must have at least 8 Charter. \n");
        }   
    }
    public void checkPassword(String pass, int digitCount ){
        //to check the num of digits in the
        for(int i=0;i<pass.length();i++){
            if(Character.isDigit(pass.charAt(i))){
                digitCount++;
            }
        }
        System.out.printf("Number of digit in password: %d \n",digitCount);
        if(digitCount<2){
            System.out.println("the password must contain at least 2 digit");
        }
        for(int i=0;i<pass.length();i++){
            if(!Character.isLetterOrDigit(pass.charAt(i)))
            System.out.println("password consists only letter and digits");
            break;
        }
        
    }
}
