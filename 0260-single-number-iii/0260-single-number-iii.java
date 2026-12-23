class Solution {
    public int[] singleNumber(int[] nums) {
        //List<Integer> list = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int c : nums){
            map.put(c, map.getOrDefault(c,0)+1);
        }

        int [] ans = {0,0};
        int j = 0;
        for(int c : nums){
            if(map.get(c)==1){
                ans[j] = c;
                j++;
            }
        }
        return ans;
    }
}