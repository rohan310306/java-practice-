public class revForloop {
    public static void main(String[] args) {
        int n = 123;
        String s = String.valueOf(n);
        int rev =0;
        for(int i =s.length()-1;i>=0;i--){
            rev = rev*10 + s.charAt(i) - '0';
        }
        System.out.println(rev);
    }
}
