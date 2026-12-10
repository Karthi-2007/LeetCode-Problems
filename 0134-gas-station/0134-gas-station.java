class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        
        int tank = 0;
        int index = 0;
        int surplus = 0;

        for(int i=0;i<gas.length;i++){
            int net = gas[i] - cost[i];
            surplus += net;
            tank += net;

            if(tank < 0){
                index = i + 1;
                tank = 0;
            }
        }

        return surplus >= 0 ? index : -1;
    }
}