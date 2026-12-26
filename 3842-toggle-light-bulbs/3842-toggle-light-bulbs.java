class Solution {

    //faster non sorting version using freq array
    public List<Integer> toggleLightBulbs(List<Integer> bulbs){
        
        List<Integer> res = new ArrayList<>();

        int[] freq = new int[101];

        for(int i : bulbs){
            freq[i]++;
        }

        for(int f = 1;f<101;f++){
            if(freq[f]%2 != 0){
                res.add(f);
            }
        }
        return res;
    }
}