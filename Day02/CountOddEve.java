public class CountOddEve {
    public static void main(String[] args) {
        int n =1234567;
        int ecount=0;
        int ocount=0;

        while(n>0){
            int temp =n%10;
            if(temp%2==0){
                ecount++;
            }
            else{
                ocount++;
            }
            n /=10;
        }
        System.out.println("even count is"+ecount);
        System.out.println("odd count is"+ocount);
    }
}
