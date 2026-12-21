class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        Set<Integer> numSet = new HashSet<>();
        for(int num : nums){
            numSet.add(num);
        }

        int longestSequence = 0;

        for(int num : numSet){
            if(!numSet.contains(num-1)){
                int currentNum = num;
                int presentCount = 1;

                while(numSet.contains(currentNum+1)){
                    currentNum++;
                    presentCount++;
                }
                longestSequence = Math.max(longestSequence, presentCount);
            }
        }
        return longestSequence;
    }
}