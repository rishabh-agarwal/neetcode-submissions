class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, Integer> map = new HashMap<>();
        List<List<String>> res = new ArrayList<>();

        for(String s: strs){
            char[] arr = s.toCharArray();
            Arrays.sort(arr);
            if(map.containsKey(String.valueOf(arr))){
                res.get(map.get(String.valueOf(arr))).add(s);
            }else{
                map.put(String.valueOf(arr), res.size());
                res.add(new ArrayList<>(Arrays.asList(s)));
            }
        }
        return res;
    }
}
