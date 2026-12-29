class Solution {
	public int minOperations(int[] nums) {
		int n = nums.length;
		
		TreeSet<Integer> st = new TreeSet<>();
		for (int num : nums) {
			st.add(num);
		}
		
		int[] unique = new int[st.size()];
		int idx = 0;
		for(int i : st){
		    unique[idx++] = i;
		}
		
		int ans = n;

		
        for (int i = 0; i < unique.length; i++) {
            int l = unique[i];
            int r = l + n -1;
            
            int j = upperBound(unique,r);
            
            int count = j - i;
            ans = Math.min(ans,n - count);
        }

		return ans;
	}

	private int upperBound(int[] arr, int target) {
		int lo = 0, hi = arr.length - 1;
		int res = arr.length;
		while (lo <= hi) {
			int mid = lo + (hi - lo) / 2;
			if (arr[mid] > target) {
				res = mid;
				hi = mid - 1;
			} else {
				lo = mid + 1;
			}
		}
		return res;
	}
}