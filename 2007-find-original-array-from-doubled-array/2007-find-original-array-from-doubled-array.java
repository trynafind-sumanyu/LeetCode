class Solution {
    public int[] findOriginalArray(int[] changed) {
        int n = changed.length;

        if(n%2 != 0){
            return new int[]{};
        }

        Arrays.sort(changed);

        Map<Integer,Integer> map = new HashMap<>();
        List<Integer> list = new ArrayList<>();
        
        for(int i : changed){
            map.put(i,map.getOrDefault(i,0)+1);
        }

        for(int i : changed){
            int twice = i*2;
            if(map.get(i)== 0){
                continue;
            }

            if(!map.containsKey(twice) || map.get(twice) == 0){
                return new int[]{};
            }

            list.add(i);
            map.put(twice,map.get(twice)-1);
            map.put(i,map.get(i)-1);

        }
        return list.stream().mapToInt(i->i).toArray();
    }
}