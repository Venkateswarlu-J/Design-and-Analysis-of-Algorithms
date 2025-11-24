import java.util.Arrays;

public class CoinChange {
    public static void main(String[] args) {
        int coins[]={2,5,10};
        int amount=24;
        findCoins(coins,amount);
    }
    public static void findCoins(int[] coins,int amount){
        int total=amount+1;
        int dp[]=new int[total];
        Arrays.fill(dp,Integer.MAX_VALUE);
        dp[0]=0;
        for(int i=1;i<total;i++){
            for(int coin:coins){
                if(i>=coin&&dp[i-coin]!=Integer.MAX_VALUE) dp[i]=Math.min(dp[i],dp[i-coin]+1);
            }
        }
        System.out.println(dp[amount]>amount?-1:dp[amount]);
    }
}
