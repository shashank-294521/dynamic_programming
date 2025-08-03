public class a03_partitionequalsum {

    public static boolean equalsubsetsum(int[] arr,int sum,int n){
        boolean[][] t=new boolean[n+1][sum+1];
        for(int i=0;i<=n;i++){
            t[i][0]=true;
        }
        for(int i=1;i<=n;i++){
            for(int j=1;j<=sum;j++){
                if(arr[i-1]<=j){
                    t[i][j]=t[i-1][j-arr[i-1]]||t[i-1][j];
                }
                else{
                    t[i][j]=t[i-1][j];
                }
            }
        }
        return t[n][sum];

    }
   public static void main(String[] args) {
    int[] arr={1,5,11,5};
    int sum=0;
    for(int i=0;i<arr.length;i++){
        sum=sum+arr[i];
    }
    if(sum%2!=0){
        System.out.println("false");
    }
    else{
        boolean res=equalsubsetsum(arr,sum/2,arr.length);
        System.out.println(res);
    }
   }

}
