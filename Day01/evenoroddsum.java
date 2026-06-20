public class evenoroddsum {
public static void main(String[] args) {
    int n=1234567;
    int eve=0;
    int odd=0;
    while(n>0){
        int dig=n%10;
        if(dig%2==0){
            eve +=dig;
        }
        else{
            odd +=dig;
        }
        n /= 10;
    }
    System.out.println("even sum is"+eve);
    System.out.println("odd sum is"+odd);

}
}