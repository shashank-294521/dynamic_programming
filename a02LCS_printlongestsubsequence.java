import java.util.ArrayList;
import java.util.List;

public class a02LCS_printlongestsubsequence {
    public static List<String> longestCommonSubsequence(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        int[][] dp=new int[m+1][n+1];
        for(int i=1;i<m+1;i++){
            for(int j=1;j<n+1;j++){
                if(s1.charAt(i-1)==s2.charAt(j-1)){
                    dp[i][j]=dp[i-1][j-1]+1;
                }
                else{
                    dp[i][j]=Math.max(dp[i-1][j],dp[i][j-1]);
                }
            }
        }
        int i=m,j=n;
        List<String> lcs = new ArrayList<>();
        while(i!=0&&j!=0){
            if(s1.charAt(i-1)==s2.charAt(j-1)){
                lcs.add(0, String.valueOf(s1.charAt(i - 1)));
                i--;
                j--;
            }
            else{
                if(dp[i-1][j]>dp[i][j-1]){
                    i--;
                }
                else{
                    j--;
                }
            }
        }
        return lcs;
    }
    public static void main(String[] args) {
        String s1 = "AGGTAB";
        String s2 = "GXTXAYB";
        List<String> res = longestCommonSubsequence(s1, s2);
        System.out.println(String.join("",res));
    }
}
