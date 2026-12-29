class Solution {
    public boolean uniqueOccurrences(int[] arr) {
       Map<Integer,Integer> cnt=new HashMap<>();
       for(int num:arr){
        cnt.put(num,cnt.getOrDefault(num,0)+1);

       } 

      Set<Integer> seen = new HashSet<>();

    for (Map.Entry<Integer, Integer> entry : cnt.entrySet()) {
        if (!seen.add(entry.getValue())) {
        return false;
    }
}

return true;
    }
}