class Solution {

    //Brute Force

    public int maximumLength(String s) {
        int n = s.length();
        Map<String,Integer> map = new HashMap<>();
        for(int i = 0;i<n;i++){
            StringBuilder sb = new StringBuilder();
            for(int j = i;j<n&&s.charAt(i) == s.charAt(j);j++){
                sb.append(s.charAt(j));
                map.put(sb.toString(),map.getOrDefault(sb.toString(),0)+1);
            }
        }
        int len = -1;
        for(Map.Entry<String,Integer> entry:map.entrySet()){
            int occurrences =  entry.getValue();

            String sub =  entry.getKey();
            
            if(occurrences >= 3){
                len = Math.max(len,sub.length());
            }
        }
        return len;
    }
}