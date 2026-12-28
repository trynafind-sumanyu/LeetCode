class Solution {
    public int bestClosingTime(String c) {
        int n = c.length();
        
        int[] leftNo = new int[n + 1];   // 'N' count in [0, i - 1]
        int[] rightYes = new int[n + 1]; // 'Y' count in [i, n - 1]

        for (int i = 0; i < n; i++) {
            leftNo[i + 1] = leftNo[i] + (c.charAt(i) == 'N' ? 1 : 0);
        }

        for (int i = n - 1; i >= 0; i--) {
            rightYes[i] = rightYes[i + 1] + (c.charAt(i) == 'Y' ? 1 : 0);
        }

        int minHour = 0;
        int minPen = n + 1;

        for (int i = 0; i <= n; i++) {
            int currPen = leftNo[i] + rightYes[i];
            if (currPen < minPen) {
                minPen = currPen;
                minHour = i; // Since we iterate 0 -> n, first strict minimum is automatically the earliest hour
            }
        }

        return minHour;
    }
}