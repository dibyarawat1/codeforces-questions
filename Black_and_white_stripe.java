import java.util.*;
public class Black_and_white_stripe {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t > 0){
            int n = sc.nextInt();
            int k = sc.nextInt();
            String s = sc.next();
            int count = 0;
            int ans = Integer.MAX_VALUE;
            for(int i = 0 ; i< k; i++){
                if(s.charAt(i) == 'W'){
                    count++;
                }
            }
            int start = 0;
            int end = k;
            ans = Math.min(ans, count);
            while(end < s.length()){
                if(s.charAt(end) == 'W'){
                    count++;
                }
                if(s.charAt(start) == 'W'){
                    count--;
                }
                end++;
                start++;
                ans = Math.min(ans, count);
            }
             System.out.println(ans);
            t--;
        }
       
    }
}
