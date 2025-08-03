public class a02LCS_longestSubstring {

    public static int longestCommonSubstring(String s1, String s2,int n,int m) {
        int[][] dp=new int[n+1][m+1];
        int maxlen=0;
        for(int i=0;i<n+1;i++){
            for(int j=0;j<m+1;j++){
                if(i==0||j==0){
                    dp[i][j]=0;
                }
            }
        }
            for(int i=1;i<n+1;i++){
                for(int j=1;j<m+1;j++){
                    if(s1.charAt(i-1)==s2.charAt(j-1)){
                        dp[i][j]=1+dp[i-1][j-1];
                        maxlen=Math.max(dp[i][j],maxlen);
                    }
                    else{
                        dp[i][j]=0;
                    }
                }
            }
            return maxlen;
        
    }
    public static void main(String[] args) {
        String s1 = "shashank";
        String s2 = "srivastava";
        int n=s1.length();
        int m=s2.length();
        int count=longestCommonSubstring(s1, s2, n, m);
        System.out.println("longest common substring is "+count);

    }
    
}
