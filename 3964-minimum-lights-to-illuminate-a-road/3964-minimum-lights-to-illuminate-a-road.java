class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] diffArr = new int[n];

        //Apply the range update for present lights using diff array technique
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int L = Math.max(0, i - lights[i]);
                int R = Math.min(n - 1, i + lights[i]);

                diffArr[L] += 1;
                if (R + 1 < n) {
                    diffArr[R + 1] -= 1;
                }
            }
        }

        int cummSum = 0;
        int count = 0;

        for (int i = 0; i < n; i++) {

            cummSum += diffArr[i];

            if (cummSum == 0) {
                count += 1;

                cummSum += 1;

                int R = Math.min(n - 1, i + 2);

                if (R + 1 < n) {
                    diffArr[R + 1] -= 1;
                }
            }
        }

        return count;

    }
}