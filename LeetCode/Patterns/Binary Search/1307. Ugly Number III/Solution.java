/* class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        int count=0;
        for(int i=1; ;i++)
        {
            if(i%a == 0 || i%b == 0 || i%c == 0)
            {
                count++;
                if(count == n)
                {
                    return i;
                }
            }
        }
    }
} */


class Solution {
    public long gcd(long a, long b) 
    {
        while (b!=0) 
        {
            long temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
    public long lcm(long a,long b,long limit) 
    {
        long g=gcd(a,b);
        if (a/g > limit/b) 
        {
            return limit;
        }
        return (a/g)*b;
    }
    public int nthUglyNumber(int n,int a,int b,int c) 
    {
        long low = 1;
        long high = Math.min(a, Math.min(b, c)) * (long)n;
        long limit = high + 1;
        long ab=lcm(a,b,limit);
        long ac=lcm(a,c,limit);
        long bc=lcm(b,c,limit);
        long abc=lcm(ab,c,limit);
        while (low < high) 
        {
            long mid=low+(high-low)/2;
            long count=mid/a + mid/b + mid/c - mid/ab - mid/ac - mid/bc + mid/abc;
            if(count>=n) 
            {
                high=mid;

            }
            else 
            {
                low=mid+1;
            }
        }

        return (int)low;
    }
}
