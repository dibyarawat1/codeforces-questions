import java.util.*;
public class FavoriteSequence {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t >0){
            int n = sc.nextInt();
            int[] arr = new int[n];
            for(int i = 0 ; i< n ; i++){
                arr[i] = sc.nextInt();

            }
            int i = 0;
            int j = n-1;
            int k = 0;
            int[] ans = new int[n];
            while(i < j){
              ans[k++] = arr[i++];
            ans[k++]  = arr[j--];
            }
            if((n&1) != 0){
            ans[k] = arr[i];
            }
            for(int a = 0 ; a < n ; a++){
                System.out.print(ans[a]+" ");
            }
            System.out.println();
            t--;
        }
    }
}
