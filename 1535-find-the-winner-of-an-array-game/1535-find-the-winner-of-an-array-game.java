class Solution {
    public int getWinner(int[] nums, int k) {
        int winner = nums[0];
        int winCount = 0;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > winner) {
                winner = nums[i];
                winCount = 1;
            } else {
                winCount++;
            }

            if (winCount == k) {
                return winner;
            }
        }

        return winner;
    }
}