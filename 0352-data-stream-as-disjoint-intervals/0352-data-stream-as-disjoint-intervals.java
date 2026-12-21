class SummaryRanges {
    Set<Integer> st;
    public SummaryRanges() {
        st = new HashSet<>();
    }
    
    public void addNum(int value) {
        st.add(value);
    }
    
    public int[][] getIntervals() {
        List<Integer> lst = new ArrayList<>(st);
        List<int[]> res = new ArrayList<>();

        Collections.sort(lst);

        for(int i = 0;i<lst.size();i++){
            int left = lst.get(i);

            while(i < lst.size() -1 && lst.get(i+1) == lst.get(i)+1){
                i++;
            }
            res.add(new int[]{left, lst.get(i)});
        }

        return res.toArray(new int[res.size()][]);
    }
}

/**
 * Your SummaryRanges object will be instantiated and called as such:
 * SummaryRanges obj = new SummaryRanges();
 * obj.addNum(value);
 * int[][] param_2 = obj.getIntervals();
 */