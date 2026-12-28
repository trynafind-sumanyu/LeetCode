class Solution {
    public List<List<Integer>> groupThePeople(int[] groupSizes) {
        int n = groupSizes.length;
        List<Integer>[] list = new ArrayList[n+1];
        List<List<Integer>> ans = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            list[i] = new ArrayList<>();
        }

        for (int i = 0; i < n; i++) {
            int size = groupSizes[i];

            list[size].add(i);
            if (list[size].size() == size) {
                ans.add(new ArrayList<>(list[size]));
                list[size] = new ArrayList<>();

            }
        }
        return ans;
    }
}