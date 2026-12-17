class Solution {
    public int[] findOriginalArray(int[] changed) {
        int n = changed.length;
        if (n % 2 != 0) {
            return new int[]{};
        }

        // Find the maximum value to size the frequency array tightly
        int maxVal = 0;
        for (int num : changed) {
            maxVal = Math.max(maxVal, num);
        }

        // Frequency array replaces both Arrays.sort() and HashMap
        int[] freq = new int[maxVal + 1];
        for (int num : changed) {
            freq[num]++;
        }

        int[] result = new int[n / 2];
        int idx = 0;

        // Iterating from 0 to maxVal processes elements in sorted order
        for (int i = 0; i <= maxVal; i++) {
            while (freq[i] > 0) {
                int twice = i * 2;
                
                // Consume one instance of 'i' first (handles i == 0 cleanly)
                freq[i]--;

                // Check bounds and availability of 'twice'
                if (twice > maxVal || freq[twice] == 0) {
                    return new int[]{};
                }

                freq[twice]--;
                result[idx++] = i;
            }
        }

        return result;
    }
}
