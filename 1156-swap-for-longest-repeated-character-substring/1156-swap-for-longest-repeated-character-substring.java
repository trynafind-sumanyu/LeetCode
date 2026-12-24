class Solution {
    public int maxRepOpt1(String s) {
        int n = s.length();

        int[] left = new int[n];
        int[] right = new int[n];

        int[] freq = new int[26];
        int max = 0;

        //Fill left array
        for (int i = 0; i < n; i++) {
            freq[s.charAt(i) - 'a']++;

            if (i > 0) {
                if (s.charAt(i - 1) == s.charAt(i)) {
                    left[i] = left[i - 1] + 1;
                } else {
                    left[i] = 1;
                }
            } else {
                left[i] = 1;
            }
            max = Math.max(max, left[i]);
        }

        //Fill right array
        for (int i = n - 1; i >= 0; i--) {
            if (i < n - 1) {
                if (s.charAt(i) == s.charAt(i + 1)) {
                    right[i] = right[i + 1] + 1;
                } else {
                    right[i] = 1;
                }
            } else {
                right[i] = 1;
            }
        }

        for (int i = 1; i < n - 1; i++) {
            if (s.charAt(i - 1) == s.charAt(i + 1) && s.charAt(i - 1) != s.charAt(i)) {
                if (freq[s.charAt(i - 1) - 'a'] == left[i - 1] + right[i + 1]) {
                    max = Math.max(max, left[i - 1] + right[i + 1]);
                } else {
                    max = Math.max(max, left[i - 1] + right[i + 1] + 1);
                }
            } else {
                if (freq[s.charAt(i) - 'a'] == left[i]) {
                    max = Math.max(max, left[i]);
                } else {
                    max = Math.max(max, left[i] + 1);
                }
            }
        }

        return max;
    }
}