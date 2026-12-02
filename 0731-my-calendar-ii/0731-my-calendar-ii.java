class MyCalendarTwo {
        List<int []> booking;
        List<int []> overlap;
    public MyCalendarTwo() {
        booking = new ArrayList<>();
        overlap = new ArrayList<>();
    }
    
    public boolean book(int startTime, int endTime) {
        for(int[] interval : overlap){
            if(Math.max(startTime,interval[0]) < Math.min(endTime,interval[1])){
                return false;
            }
        }

        for(int[] interval : booking){
            int overlapstart = Math.max(startTime,interval[0]);
            int overlapend = Math.min(endTime,interval[1]);
            if(overlapstart < overlapend){
                overlap.add(new int[]{overlapstart,overlapend});
            }
        }

        booking.add(new int[] {startTime,endTime});
        return true;
    }
}

/**
 * Your MyCalendarTwo object will be instantiated and called as such:
 * MyCalendarTwo obj = new MyCalendarTwo();
 * boolean param_1 = obj.book(startTime,endTime);
 */