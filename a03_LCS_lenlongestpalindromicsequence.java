public class a03_LCS_lenlongestpalindromicsequence {

    public  static int longestpalindromicsequence(String s1,String s2){
        int n=s1.length();
        int m=n;
        int[][] dp=new int[m+1][n+1];
        for(int i=1;i<m+1;i++){
            for(int j=1;j<n+1;j++){
                if(s1.charAt(i-1)==s2.charAt(j-1)){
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
        String s1="babad";
        StringBuilder str=new StringBuilder(s1);
        str.reverse();
        String s2=str.toString();
        int length=longestpalindromicsequence(s1, s2);
        System.out.println(length);

    }
}
