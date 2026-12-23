class Solution {
    public int largestAltitude(int[] gain) {
        int n = gain.length;
        int sum=0;
        int maxAltitude=0;
        for(int i=0;i<n;i++)
        {
         sum+=gain[i];
         maxAltitude = Math.max(maxAltitude,sum);
        }
        return maxAltitude;
    }
}