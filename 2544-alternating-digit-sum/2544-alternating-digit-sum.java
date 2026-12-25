class Solution {
    public int alternateDigitSum(int n) {

       ArrayList<Integer> list=new ArrayList<>();
       while(n!=0){
        int digit=n%10;
        list.add(digit);
        n/=10;
       }
       int len=list.size();
       int sum=0;
       int sign = 1; 
        for (int i = list.size() - 1; i >= 0; i--) {
            sum += sign * list.get(i);
            sign *= -1;
        }
       
       
       return sum;
    }
}