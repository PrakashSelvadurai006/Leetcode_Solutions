class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n=items.length;
        int max=0;
        long minPrice=Long.MAX_VALUE;

        for(int i=0;i<n;i++){
            max=Math.max(max,items[i][0]);
            minPrice=Math.min(minPrice,items[i][1]);
        }

        int[] freq=new int[max+1];

        for(int i=0;i<n;i++){
            freq[items[i][0]]++;
        }

        for(int i=1;i<=max;i++){
            if(freq[i]>0){
                for(int j=i;j<=max;j+=i){
                    if(j!=i)
                        freq[i]+=freq[j];
                }
            }
        }

        Arrays.sort(items,(a,b)->Integer.compare(a[1],b[1]));

        long ans=0;
        long rem=budget;

        for(int i=0;i<n;i++){
            int factor=items[i][0];
            int price=items[i][1];

            if(price>=2*minPrice)
                break;

            int gain=freq[factor]-1;

            if(gain>0){
                long take=Math.min(gain,rem/price);

                ans+=take*2;
                rem-=take*price;
            }
        }

        ans+=rem/minPrice;

        return (int)ans;
    }
}
