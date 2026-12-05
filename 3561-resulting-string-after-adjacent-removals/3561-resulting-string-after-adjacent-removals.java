class Solution {
    public String resultingString(String s) {
     List<Character> merged=new ArrayList<>();

     for(char c:s.toCharArray()){
        if(!merged.isEmpty() && (Math.abs(merged.get(merged.size()-1)-c)==1 
                || Math.abs(merged.get(merged.size()-1)-c)==25)){
                    merged.remove(merged.size()-1);
                }
        else{
            merged.add(c);
        }
     }

        char[] arr=new char[merged.size()];
        for(int i=0;i<merged.size();i++){
            arr[i]=merged.get(i);
        }
        return new String(arr);
     }   
    
}