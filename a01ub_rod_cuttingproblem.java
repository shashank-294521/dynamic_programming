public class a01ub_rod_cuttingproblem {
    // cutting the rod in such a way that we can maximize the profit
    // given the rod length
    // the price array 
    // the lengtharray
    // sometimes length array is not given and we have to calculate it

    public static int cut_rod(int[] lengths,int[] prices,int rodlength){
        int n=lengths.length;
        int[][] t=new int[n+1][rodlength+1];
        for(int i=0;i<n+1;i++){
            for(int j=0;j<rodlength+1;j++){
                t[i][j]=0;
                t[i][0]=1;
            }
        }
        for(int i=1;i<n+1;i++){
            for(int j=1;j<rodlength+1;j++){
                if(lengths[i-1]<=j){
                    t[i][j]=Math.max(prices[i-1]+t[i][j-lengths[i-1]],t[i-1][j]);
                }
                else{
                    t[i][j]=t[i-1][j];
                }
            }
        }
        return t[n][rodlength];
    
    }
    public static void main(String[] args) {
        int rodlength=8;
        int[] prices={1,5,8,9,10,17,17,20};
        int[] length={1,2,3,4,5,6,7,8};
        int maxprofit=cut_rod(length,prices,rodlength);
        System.out.println("Maximum profit is: "+maxprofit);
    }
}
