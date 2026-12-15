class Solution {
    public boolean isAnagram(String s, String t) {
        HashMap<Character, Integer> sfreq = new HashMap<>();
        HashMap<Character, Integer> tfreq = new HashMap<>();

        if(s.length()!=t.length()){
            return false;
        }

        for(int i=0; i<s.length(); i++){
            sfreq.put(s.charAt(i), sfreq.getOrDefault(s.charAt(i), 0)+1);
            tfreq.put(t.charAt(i), tfreq.getOrDefault(t.charAt(i), 0)+1);
        }

        for(Map.Entry<Character,Integer> entry : sfreq.entrySet()){
            if(!Objects.equals(tfreq.get(entry.getKey()), entry.getValue())){
                return false;
            }
        }

        return true;
    }
}