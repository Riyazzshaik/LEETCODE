class Solution {
    public int findDelayedArrivalTime(int arrivalTime, int delayedTime) {
        int total= arrivalTime + delayedTime;
        int sum= 0;
        if(total>=24){
            sum=total-24;
            return sum;
        }
    return total;
    }
}