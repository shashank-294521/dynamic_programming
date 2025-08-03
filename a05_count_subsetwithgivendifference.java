public class a05_count_subsetwithgivendifference {
    
    public static int count_subsetwithgivensum(int[] arr, int sum,int n){
        int[][] t=new int[n+1][sum+1];
        for(int i=0;i<n+1;i++){
            for(int j=0;j<sum+1;j++){
                t[i][j]=0;
                t[i][0]=1;
            }
        }
        for(int i=1;i<n+1;i++){
            for(int j=1;j<sum+1;j++){
                if(arr[i-1]<=j){
                    t[i][j]=t[i-1][j-arr[i-1]]+t[i-1][j];
                }
                else{
                    t[i][j]=t[i-1][j];
                }
            }
        }
        return t[n][sum];
    }
    public static void main(String[] args) {
        int[] arr={1,1,2,3};
        int diff=1;
        // s1+s2=arrsum   and s1-s2=diff    by solvig the equaltions we get 2s1=diff+arrsum=> s1=(diff+arrsum)/2
        int arrsum=0;
        for(int i=0;i<arr.length;i++){
            arrsum=arrsum+arr[i];
        }
        int sum=(diff+arrsum)/2;
        int count=count_subsetwithgivensum(arr,sum,arr.length);
        System.out.println("the count of subset with given difference is "+count);

    }
}
