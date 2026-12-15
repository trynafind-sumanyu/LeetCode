class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> prev = new ArrayList<>();

        for(int i = 0;i<rowIndex+1;i++){
            List<Integer> curr = new ArrayList<>();
            
            curr.add(1); // Leading 1

            for (int j = 1; j < i; j++) {
                curr.add(prev.get(j - 1) + prev.get(j));
            }

            if (i > 0) {
                curr.add(1); // Trailing 1
            }
            prev=curr;
        }

        return prev;
    }
}