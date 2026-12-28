class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> values = new HashSet<>();
        for(int num : nums){
            values.add(num);
        }
        int longestLength = 0;
        for(int value : values){
            if(values.contains(value-1))
                continue;
            
            int currentLength = 1;
            int nextValue = value+1;
            
            while(values.contains(nextValue)){
                currentLength++;
                nextValue = nextValue+1;
            }
            longestLength = Math.max(currentLength, longestLength);
        }
        return longestLength;
    }
}