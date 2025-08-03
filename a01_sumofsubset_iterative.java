import java.util.Arrays;
public class a01_sumofsubset_iterative {

    public static int knapsack(int[] wt,int[] val,int weight,int n){
        int[][] t=new int[n+1][weight+1];
        for(int i=0;i<n+1;i++){
            for(int j=0;j<weight+1;j++){
                t[i][j]=-1;
            }
        }
        for(int i=0;i<n+1;i++){
            for(int j=0;j<weight+1;j++){
                if(i==0||j==0){
                    t[i][j]=0;
                }
                else if(wt[i-1]<=j){
                    t[i][j]=Integer.max(val[i-1]+t[i-1][j-wt[i-1]],t[i-1][j]);
                }
                else{
                    t[i][j]=t[i-1][j];
                }
            }
        }
        System.out.println(Arrays.deepToString(t));
        return t[n][weight];
    }
    public static void main(String[] args) {
        int[] wt={1,3,4,5};
    int[] price={1,4,5,7};
    int weight=7;
    int n=wt.length;
   int max= knapsack(wt,price,weight,n);
   System.out.println(max);
    }
}
