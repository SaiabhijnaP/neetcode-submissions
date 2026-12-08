class Solution {
    public int[] getConcatenation(int[] nums) {
        
        
        
        int n = nums.length;
        Stack<Integer> st = new Stack<>();
        int ans[] = new int[2*n];
        int x = 0;
        for(int i=0;i<2;i++){
            for(int j = n-1;j>=0;j--){
                st.push(nums[j]);
            }
            while(!st.isEmpty()){
                ans[x++] = st.pop();
            }

        }
        return ans;
    }
}