
public class a02ub_min_no_ofcoin_required {

    public static int minrequired(int[] coin,int sum){
        int n=coin.length;
        int[][] t=new int[n+1][sum+1];
        for(int i=0;i<n+1;i++){
            t[i][0]=0;
        }
        for(int j=0;j<sum+1;j++){
            t[0][j]=Integer.MAX_VALUE-1;
        }
        for(int j=1;j<sum+1;j++){
            if(j%coin[0]==0){
                t[1][j]=j/coin[0];
            }
            else{
                t[1][j]=Integer.MAX_VALUE-1;
            }
        }
        for(int i=2;i<n+1;i++){
            for(int j=1;j<sum+1;j++){
                if(coin[i-1]<=j){
                    t[i][j]=Math.min(t[i][j-coin[i-1]]+1,t[i-1][j]);
                }
                else{
                    t[i][j]=t[i-1][j];
                }
            }
        }
        return t[n][sum]==Integer.MAX_VALUE-1?-1:t[n][sum];
    }
    public static void main(String[] args) {
        int[] arr={1,2,3};
        int sum=5;
        int count=minrequired(arr,sum);
        System.out.println(count);
    }
}
