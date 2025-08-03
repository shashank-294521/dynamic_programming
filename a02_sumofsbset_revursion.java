public class a02_sumofsbset_revursion {
   public static int knapsack(int[] wt ,int[]val, int weight,int n){
    if(n==0||weight==0){
        return 0;
    }
    if(wt[n-1]<=weight){
        return Integer.max(val[n-1]+knapsack(wt, val, weight-wt[n-1], n-1),knapsack(wt, val, weight, n-1));
    }
    else {
        return knapsack(wt, val, weight, n-1);
    }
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
