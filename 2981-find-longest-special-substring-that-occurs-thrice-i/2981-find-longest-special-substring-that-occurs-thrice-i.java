class Solution {

    public record Pair<K,V>(K key, V value){}

    //Optimised space-time optimization for strings operations

    public int maximumLength(String s) {
        int n = s.length();

        Map<Pair<Character,Integer>,Integer> map = new HashMap<>();

        for(int i = 0;i<n;i++){

            for(int j = i;j<n&&s.charAt(i) == s.charAt(j);j++){
                Pair<Character,Integer> p = new Pair<>(s.charAt(j),j-i+1);
                map.put(p,map.getOrDefault(p,0)+1);
            }
        }

        int len = -1;
        for(Map.Entry<Pair<Character,Integer>,Integer> entry:map.entrySet()){
            int occurrences =  entry.getValue();

            int subLen =  entry.getKey().value;

            if(occurrences >= 3){
                len = Math.max(len,subLen);
            }
        }
        return len;
    }
}