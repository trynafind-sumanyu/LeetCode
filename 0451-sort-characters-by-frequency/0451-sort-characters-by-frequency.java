class Solution {
    public String frequencySort(String s) {
        Map<Character, Integer> map = new HashMap<>();


        for (int i = 0; i < s.length(); i++) {
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
        }

        List<Map.Entry<Character, Integer>> list = new ArrayList<>(map.entrySet());

        list.sort((a,b) -> b.getValue() - a.getValue());

        StringBuilder sb = new StringBuilder();

        for(Map.Entry<Character, Integer> entry : list){
            sb.append(entry.getKey().toString().repeat(entry.getValue()));
        }

        return sb.toString();
    }

}