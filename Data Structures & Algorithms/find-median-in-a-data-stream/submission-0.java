class MedianFinder {
    private PriorityQueue<Integer> left;
    private PriorityQueue<Integer> right;
    public MedianFinder() {
        left = new PriorityQueue<>(Collections.reverseOrder());
        right = new PriorityQueue<>();
    }
    
    public void addNum(int num) {
        if(left.isEmpty() || right.isEmpty()){
            left.offer(num);
        }else{
            if(num < right.peek()){
                left.offer(num);
            }else{
                right.offer(num);
            } 
        }
        
        if(left.size() - right.size() > 1){
            right.offer(left.poll());
        }
        if(left.size() < right.size()){
            left.offer(right.poll());
        }
    }
    
    public double findMedian() {
        if((left.size() + right.size()) % 2 == 1){
            return (double)left.peek();
        }else{
            return (left.peek() + right.peek()) / 2.0;
        }
    }
}
