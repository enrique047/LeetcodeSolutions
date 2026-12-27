//Decode Ways
//Tabulation
class Solution {
    public int numDecodings(String s) {
        int n = s.length();

        int[] dp = new int[n + 1];

        dp[n] = 1;

        for(int i = n - 1 ; i >= 0 ; i--){
            if(s.charAt(i) == '0'){
                dp[i] = 0;
            }else{
                //take one
                dp[i] = dp[i + 1];

                //take two
                if(i + 1 < n){
                    int num = Integer.parseInt(s.substring(i , i + 2));

                    if(num >= 10 && num <= 26 ){
                        dp[i] = dp[i+1] + dp[i+2];
                    }
                }
            }
        }

        return dp[0];
    }
}


//Memoization
class Solution {
    int n ;
    int[] t;

    public int numDecodings(String s) {
        n = s.length();
        t = new int[n+1];

        return solve(0 , s);
    }

    public int solve(int idx ,  String s){
        if(idx == n){
            return 1;
        }

        if(s.charAt(idx) == '0'){
            return 0;
        }
        
        if(t[idx] != 0){
            return t[idx];
        }

        //take one digit
        int oneTake = solve(idx + 1 , s);

        //take 2 digit
        int twoTake = 0;
        if(idx + 1 < n){
            int num = Integer.parseInt(s.substring(idx , idx + 2));

            if(num >= 10 && num <= 26 ){
                twoTake = solve(idx + 2 , s);
            }
        }
        return t[idx] = twoTake + oneTake;
    }
}
