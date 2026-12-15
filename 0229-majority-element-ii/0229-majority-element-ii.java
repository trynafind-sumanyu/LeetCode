class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int elem1 = 0, elem2 = 0;

        int counter1 = 0, counter2 = 0;

        for (int i : nums) {
            if (counter1 == 0 && i != elem2) {
                elem1 = i;
                counter1++;
            } else if (counter2 == 0 && i != elem1) {
                elem2 = i;
                counter2++;
            } else if (i == elem1) {
                counter1++;
            } else if (i == elem2) {
                counter2++;
            } else {
                counter1--;
                counter2--;
            }

        }

        // Verify if the elements appeared more than n/3 times

        counter1 = 0;
        counter2 = 0;

        int min = nums.length / 3;
        List<Integer> ans = new ArrayList<>();

        for (int i : nums) {
            if (i == elem1) {
                counter1++;
            }
            else if (elem2 == i) {
                counter2++;
            }

        }

        if (counter1 > min) {
            ans.add(elem1);
        }

        if (counter2 > min) {
            ans.add(elem2);
        }

        return ans;
    }
}