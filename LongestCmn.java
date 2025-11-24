public class LongestCmn {
    public static void main(String[] args) {
        String str1="ABCDEF";
        String str2="AEBDF";
        int n=str1.length();
        int m=str2.length();
        int dp[][]=new int[n+1][m+1];
        for(int ind=1;ind<=n;ind++){
            for(int j=1;j<=m;j++){
                if(str1.charAt(ind-1)==str2.charAt(j-1)){
                    dp[ind][j]=dp[ind-1][j-1]+1;
                }
                else dp[ind][j]=Math.max(dp[ind-1][j],dp[ind][j-1]);
            }
        }
        System.out.println(dp[n][m]);
    }
}
