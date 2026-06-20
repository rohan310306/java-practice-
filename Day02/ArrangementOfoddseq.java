public class ArrangementOfoddseq {
    public static void main(String[] args) {
        int n =361589;
        String s =String.valueOf(n);
        String odd ="";
        String even ="";
        int sum =0;
        int ocount=0;
        int ecount=0;
        for(int i=0;i<s.length();i++){
            char ch =s.charAt(i);
            
            if((ch-'0')%2==0){
                even += ch;
                ecount++;
            }
            else{
                odd += ch;
                sum += ch-'0';
                ocount++;
            }

        }
        System.out.println(odd);
        System.out.println(odd+even);
        System.out.println("sum is"+sum);
        System.out.println(odd+ocount+even+ecount);
    }
}
