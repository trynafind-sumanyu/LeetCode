class Solution {

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        return nums1.length > nums2.length ? bs(nums2, nums1) : bs(nums1, nums2);
    }

    private double bs(int[] nums1, int[] nums2) {
        int m = nums1.length;
        int n = nums2.length;

        int l = 0;
        int r = m;

        while (l <= r) {
            int Px = l + (r - l) / 2; // mid -> From nums1

            int Py = (m + n + 1) / 2 - Px; // from nums2

            //Left half ke elements
            int x1 = Px == 0 ? Integer.MIN_VALUE : nums1[Px - 1];
            int x2 = Py == 0 ? Integer.MIN_VALUE : nums2[Py - 1];

            //Right half ke elements
            int x3 = Px == m ? Integer.MAX_VALUE : nums1[Px];
            int x4 = Py == n ? Integer.MAX_VALUE : nums2[Py];

            if (x1 <= x4 && x2 <= x3) {
                if ((m + n) % 2 == 1) {
                    return (double) Math.max(x1, x2);
                }

                return (Math.max(x1, x2) + Math.min(x3, x4)) / 2.0;
            }

            if (x1 > x4) {
                r = Px - 1;
            } else {
                l = Px + 1;
            }

        }

        return -1.0;
    }
}