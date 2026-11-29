class Solution {
    public int fib(int n) {
        if(n <= 0){
            return n;
        }

        int first = 0;
        int second = 1;

        for(int i = 0; i < n; i++){
            System.out.print(first + " ");
            int next = first + second;
            first = second;
            second = next;
        }
        return first;
    }
}