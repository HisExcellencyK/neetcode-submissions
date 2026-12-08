class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int highestCounter = 0;
        int cnt = 0;

        for (int i = 0; i <= nums.length-1; i++){
            if (nums[i] == 0) {
                // Record the highest counter value    
                if (cnt > highestCounter) {
                    highestCounter = cnt;
                }
                // Reset the counter
                cnt = 0;
            } else {
                // Increase the counter
                cnt++;
            }
        }

        if (cnt > highestCounter) {
                    highestCounter = cnt;
        }
        return highestCounter;
    }

}