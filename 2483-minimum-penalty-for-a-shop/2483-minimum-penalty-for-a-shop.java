class Solution {
    public int bestClosingTime(String c) {
        int minHour = 0;
        int minPenalty = 0;
        int currPenalty = 0;

        for (int i = 0; i < c.length(); i++) {
            currPenalty += (c.charAt(i) == 'Y') ? -1 : 1;
            if (currPenalty < minPenalty) {
                minPenalty = currPenalty;
                minHour = i + 1;
            }
        }

        return minHour;
    }
}