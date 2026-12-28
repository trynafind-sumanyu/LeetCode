class Solution {
    public int[] kWeakestRows(int[][] mat, int k) {
        int m = mat.length;
        
        // Max-heap: strongest rows (most soldiers, or largest index on tie) sit at the top
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>(
            (a, b) -> a[1] != b[1] ? Integer.compare(b[1], a[1]) : Integer.compare(b[0], a[0])
        );
        
        for (int i = 0; i < m; i++) {
            int soldiers = countSoldiers(mat[i]);
            maxHeap.offer(new int[]{i, soldiers});
            
            // Evict the strongest row whenever size exceeds k
            if (maxHeap.size() > k) {
                maxHeap.poll();
            }
        }
        
        // Extract from weakest to strongest by filling the answer array backwards
        int[] ans = new int[k];
        for (int i = k - 1; i >= 0; i--) {
            ans[i] = maxHeap.poll()[0];
        }
        
        return ans;
    }
    
    // Binary search for the first 0 (which equals the total count of 1s)
    private int countSoldiers(int[] row) {
        int left = 0, right = row.length;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (row[mid] == 1) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }
}
