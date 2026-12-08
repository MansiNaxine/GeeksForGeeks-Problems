class Solution {
    public ArrayList<Integer> nextLargerElement(int[] arr) {
        // code here
        
        //Using Monotonic Stack
               int n = arr.length;
               ArrayList<Integer> answer = new ArrayList<>();

               Stack<Integer> st = new Stack<>();

               for(int i = n - 1; i >= 0; i--) {

                   while(!st.isEmpty() && st.peek() <= arr[i]) {
                       st.pop();
                   }

                   if(st.isEmpty()) answer.add(-1);
                   else answer.add(st.peek());

                   st.push(arr[i]);
               }

                Collections.reverse(answer);
                
                return answer;
        
    }
}