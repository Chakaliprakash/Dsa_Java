class Solution {
    public int subarraySum(int[] arr, int k) {
        Map<Integer,Integer>map=new HashMap<>();
        map.put(0,1);
        int n=arr.length,count=0,prefix=0;

        for(int num:arr) {
            prefix+=num;
            int remain=prefix-k;
            count+=map.getOrDefault(remain,0);
            map.put(prefix,map.getOrDefault(prefix,0)+1);
        }
        return count;
    }
}