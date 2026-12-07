class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> ad = new ArrayList<>();

        for(int i=0;i<numCourses;i++){
            ad.add(new ArrayList<>());
        }

        int[] indegree = new int[numCourses];

        for(int[] pq : prerequisites){
            ad.get(pq[1]).add(pq[0]);
            indegree[pq[0]]++;
        }

        Queue<Integer> pq = new LinkedList<>();
        for(int i=0;i<numCourses;i++){
            if(indegree[i] == 0){
                pq.add(i);
            }
        }

        int count = 0;

        while(!pq.isEmpty()){
            int node = pq.poll();
            count++;

            for(int num : ad.get(node)){
                indegree[num]--;
                if(indegree[num] == 0){

                    pq.offer(num);
                }
            }
        }
        return count == numCourses;
    }
}