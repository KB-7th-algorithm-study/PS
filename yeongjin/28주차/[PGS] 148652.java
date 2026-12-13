class Solution {
    public int solution(int n, long l, long r) {
        return (int)solve(n, 0, (long)Math.pow(5,n) - 1, l-1, r-1);
    }

    private long solve(int n, long start, long end, long l, long r) {
        if(r < start || end < l) {
            return 0;
        }

        if(l <= start && end <= r) {
            return (long) Math.pow(4,n);
        }

        long unit = (end - start + 1) / 5;
        long sum = 0;

        for(int i = 0; i < 5; i++) {
            if(i == 2) continue;

            long nextStart = start + unit * i;
            long nextEnd = nextStart + unit - 1;
            sum += solve(n - 1, nextStart, nextEnd, l, r);
        }

        return sum;
    }
}
