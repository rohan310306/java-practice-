import java.util.Scanner;
public class checkeve {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count =0;
        int ocount=0;
        while(n>0){
            int dig =n%10;
            if(dig%2==0){
                count++;
            }
            else{
                ocount++;
            }
            n=n/10;
        }
        
        System.out.println("Number of even digits in "+n+" is "+count);
        System.out.println("Number of odd digits in "+n+" is "+ocount);
    }
    
}
