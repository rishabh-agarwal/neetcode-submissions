class Solution {
    final char DELIMITER = '~';
    public String encode(List<String> strs) {

        if(strs.isEmpty()) return "";
        StringBuilder sb = new StringBuilder();

        for(String str: strs){
            sb.append(str);
            sb.append(DELIMITER);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        char[] arr = str.toCharArray();
        StringBuilder sb = new StringBuilder();

        for(int i=0; i<arr.length; i++){
            if(arr[i]!=DELIMITER){
                sb.append(arr[i]);
            }else if(arr[i]==DELIMITER){
                result.add(sb.toString());
                sb.setLength(0);
            }
        }
        return result;
    }
}