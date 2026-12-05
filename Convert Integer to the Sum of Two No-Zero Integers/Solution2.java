class Solution {
    public int[] getNoZeroIntegers(int n) {
        int a = n;
        int b = 0;

        int placeHolder = 1;

        while(n > 1) {
            int take = 1;
            if(n % 10 == 1) {
                take =2;
            }

            a = a - take * placeHolder;
            b = b + take * placeHolder;
            n = (n-take)/10;
            placeHolder *= 10;
        } 

        return new int[]{a, b};
    }
}
