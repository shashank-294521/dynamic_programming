public class a03_LCS_lenlongestrepeatingsubseq {

    public static int lengthrepeatingsubsequence(String s1){
        int m=s1.length();
        int n=m;
        int[][] dp=new int[m+1][n+1];
        for(int i=1;i<m+1;i++){
            for(int j=1;j<n+1;j++){
                if(s1.charAt(i-1)==s1.charAt(j-1)&&i!=j){
                    dp[i][j]=1+dp[i-1][j-1];
                }
                else{
                    dp[i][j]=Math.max(dp[i-1][j],dp[i][j-1]);
                }
            }
        }
        return dp[m][n];
    }
    public static void main(String[] args) {
        String s1="AABEBCDD";
        int len=lengthrepeatingsubsequence(s1);
        System.out.println("the loongest repeating subsequence is "+len);
    }
}
