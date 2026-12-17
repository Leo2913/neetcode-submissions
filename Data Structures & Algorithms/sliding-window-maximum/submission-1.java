class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int[] res = new int[nums.length - k + 1];
        Deque<Integer> deque = new ArrayDeque<>();
        int r = 0;
        while(r < nums.length){
            while(!deque.isEmpty() && nums[deque.peekLast()] <= nums[r]){
                deque.pollLast();
            }
            deque.offerLast(r);
            if(r >= k && r - k == deque.peekFirst()){
                deque.pollFirst();
            } 
            if(r >= (k - 1)){
                res[r - (k - 1)] = nums[deque.peekFirst()];
            }   
            r++;
        }
        return res;
    }
}
