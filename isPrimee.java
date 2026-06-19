import java.util.Scanner;
public class isPrimee {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        boolean isP=true;
        if(n<=1){
            isP =false;
        }
        else{
            for(int i=2;i<n;i++){
                if(n%i==0){
                    isP = false;
                    break;
                }
            }
            
        }
        if(isP){
            System.out.println(n+ "is prime");
        }
        else{
            System.out.println(n+" is not prime");
        }

    }
    
}
