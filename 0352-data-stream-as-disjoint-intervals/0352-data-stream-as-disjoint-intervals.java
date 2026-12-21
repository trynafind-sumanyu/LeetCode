class SummaryRanges {
    // Key = start of interval, Value = end of interval
    TreeMap<Integer, Integer> map;

    public SummaryRanges() {
        map = new TreeMap<>();
    }

    public void addNum(int value) {
        // 1. Find the interval starting at or before 'value'
        Integer prevStart = map.floorKey(value);
        
        // Check if 'value' is already covered inside that interval (e.g., [1, 3] and value = 2)
        if (prevStart != null && map.get(prevStart) >= value) {
            return;
        }

        // 2. Find the first interval starting strictly after 'value' (upper_bound)
        Integer nextStart = map.higherKey(value);

        // Check if we can attach to the left interval (prevEnd == value - 1)
        boolean mergeWithPrev = (prevStart != null && map.get(prevStart) == value - 1);
        
        // Check if we can attach to the right interval (nextStart == value + 1)
        boolean mergeWithNext = (nextStart != null && nextStart == value + 1);

        if (mergeWithPrev && mergeWithNext) {
            // Bridge both intervals: [prevStart, prevEnd] + value + [nextStart, nextEnd]
            map.put(prevStart, map.get(nextStart));
            map.remove(nextStart);
        } else if (mergeWithPrev) {
            // Extend the previous interval's end to 'value'
            map.put(prevStart, value);
        } else if (mergeWithNext) {
            // Shift the next interval's start back to 'value'
            map.put(value, map.get(nextStart));
            map.remove(nextStart);
        } else {
            // Disjoint number: create a brand new single-element range
            map.put(value, value);
        }
    }

    public int[][] getIntervals() {
        int[][] res = new int[map.size()][2];
        int i = 0;
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            res[i][0] = entry.getKey();
            res[i][1] = entry.getValue();
            i++;
        }
        return res;
    }
}
