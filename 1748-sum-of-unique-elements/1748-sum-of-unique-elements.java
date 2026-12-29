class Solution {
    public int sumOfUnique(int[] nums) {
        Map<Integer,Integer> cnt=new HashMap<>();
        for(int num:nums){
            cnt.put(num,cnt.getOrDefault(num,0)+1);
        }
        int sum=0;
        for(Map.Entry<Integer,Integer> entry: cnt.entrySet()){
            if(entry.getValue()==1){
                sum+=entry.getKey();
            }
        }
        
        return sum;
    }
}