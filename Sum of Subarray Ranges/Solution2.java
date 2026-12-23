class Solution {
    int n;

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

    public long subArrayRanges(int[] nums) {
        n = nums.length;
        int[] NSL = nextSmallerElementLeft(nums);
        int[] NSR = nextSmallerElementRight(nums);
        long totalSumMin = 0;
        for(int i=0;i<n;i++) {
            long left = i - NSL[i];
            long right = NSR[i] - i;
            long totalWays = left * right;
            totalSumMin += totalWays * nums[i];
        }

        int[] NGL = nextGreaterElementLeft(nums);
        int[] NGR = nextGreaterElementRight(nums);
        long totalSumMax = 0;
        for(int i=0;i<n;i++) {
            long left = i - NGL[i];
            long right = NGR[i] - i;
            long totalWays = left * right;
            totalSumMax += totalWays * nums[i];
        }

        return totalSumMax - totalSumMin;
    }

    private int[] nextGreaterElementLeft(int[] arr) {
        int[] left = new int[n];
        Stack<Integer> stack = new Stack<>();
        for(int i=0;i<n;i++) {
            if(stack.isEmpty()) {
                left[i] = -1;
            } else {
                while(!stack.isEmpty() && arr[stack.peek()] <= arr[i]) {
                    stack.pop();
                }

                left[i] = stack.isEmpty()? -1: stack.peek();
            }

            stack.add(i);
        }

        return left;
    }

    private int[] nextGreaterElementRight(int[] arr) {
        int[] right = new int[n];
        Stack<Integer> stack = new Stack<>();
        for(int i=n-1;i>=0;i--) {
            if(stack.isEmpty()) {
                right[i] = n;
            } else {
                while(!stack.isEmpty() && arr[stack.peek()] < arr[i]) {
                    stack.pop();
                }
                right[i] = stack.isEmpty()? n: stack.peek();
            }

            stack.add(i);
        }

        return right;
    }
}
