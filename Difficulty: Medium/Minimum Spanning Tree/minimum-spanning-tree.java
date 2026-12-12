class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        // code here
     //Prim's Algorithm
            //take visited array and priority Queue
            int[] visited = new int[adj.size()];
            PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.weight, b.weight));
            pq.add(new Pair(0, 0));
            int sum = 0;

            while(!pq.isEmpty()) {
                Pair currP = pq.remove();
                int currEle = currP.element;
                int currWt = currP.weight;
                
                if(visited[currEle] == 0) sum += currWt;
                visited[currEle] = 1;
                

                for(List<Integer> currList : adj.get(currEle)) {
                    int innerEle = currList.get(0);
                    int innerWt = currList.get(1);

                    if(visited[innerEle] == 0) {
                        pq.add(new Pair(innerEle, innerWt));
                    }
                }
            }

            return sum;

        }
}

    class Pair {
        int element;
        int weight;

        Pair(int element, int weight) {
            this.element = element;
            this.weight = weight;
        }
    }

