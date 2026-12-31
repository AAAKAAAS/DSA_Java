class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String , Integer> abc = new HashMap<>();
        for(String s:arr)abc.put(s,abc.getOrDefault(s,0)+1);
        for(String s:arr){
            if(abc.get(s)==1){k--;if(k==0)return s;}
        }
        return "";
    }
}