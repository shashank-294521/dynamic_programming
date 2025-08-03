import java.util.Arrays;

public class a03_count_subsetsum_givensum {
    public static int CountSubsetsumGivenSum(int[] arr ,int sum){
        int n=arr.length;
        int[][] t=new int[n+1][sum+1];
        for(int i=0;i<=n;i++){
            for(int j=0;j<=sum;j++){
                t[i][j]=0;
                t[i][0]=1;
            }
        }
        System.out.println(Arrays.deepToString(t));
        for(int i=1;i<=n;i++){
            for(int j=1;j<=sum;j++){
                if(arr[i-1]<=j){
                    t[i][j]=t[i-1][j-arr[i-1]]+t[i-1][j];
                }
                else{
                    t[i][j]=t[i-1][j];
                }
            }
        }
        System.out.println(Arrays.deepToString(t));
        return t[n][sum];
    }
    public static void main(String[] args) {
        int[] arr={2,3,5,6,8,10};
        int target_sum=10;
        int count = CountSubsetsumGivenSum(arr,target_sum);
        System.out.println(count);

    }
}
