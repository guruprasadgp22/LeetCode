class Solution {
    int n;
    int MOD = 1_000_000_007;
    public int sumSubarrayMins(int[] arr) {
        n = arr.length;

        int[] NSL = nextSmallerElementLeft(arr);
        int[] NSR = nextSmallerElementRight(arr);

        long total = 0;

        for(int i=0;i<n;i++) {
            long left = i - NSL[i];
            long right = NSR[i] - i;

            long totalWays = left * right;
            total = (total + (arr[i] * totalWays % MOD)) % MOD;
        }

        return (int)total;
    }

    private int[] nextSmallerElementLeft(int[] arr) {
        int[] left = new int[n];
        Stack<Integer> stack = new Stack<>();
        for(int i=0;i<n;i++) {
            if(stack.isEmpty()) {
                left[i] = -1;
            } else {
                while(!stack.isEmpty() && arr[stack.peek()] > arr[i]) {
                    stack.pop();
                }
                left[i] = stack.isEmpty()? -1: stack.peek();
            }
            stack.add(i);
        }

        return left;
    }

    private int[] nextSmallerElementRight(int[] arr) {
        int[] right = new int[n];
        Stack<Integer> stack = new Stack<>();
        for(int i=n-1;i>=0;i--) {
            if(stack.isEmpty()) {
                right[i] = n;
            } else {
                while(!stack.isEmpty() && arr[stack.peek()] >= arr[i]) {
                    stack.pop();
                }
                right[i] = stack.isEmpty()? n: stack.peek();
            }

            stack.add(i);
        }

        return right;
    }
}
