class Solution {
    public static boolean chkBit(int a, int b){
        return (a&(1<<b))!=0;
    }

    public int singleNumber(int[] arr) {
        int n = arr.length;
        int ans = 0;
        for(int bit=0;bit<32;bit++){
            int setBcount=0;
            for(int i=0;i<n;i++){
                if(chkBit(arr[i], bit) == true){
                    setBcount++;
                }
            }
            if(setBcount % 3 == 1){
                ans+=(1<<bit);
            }
        }
        return ans;
    }
}