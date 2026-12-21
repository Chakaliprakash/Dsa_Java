class Solution {
    public List<Integer> majorityElement(int[] arr) {
        int n=arr.length;
        Map<Integer,Integer>map=new HashMap<>();
        List<Integer>list=new ArrayList<>();

        for(int num:arr) {
            int count=map.getOrDefault(num,0)+1;
            map.put(num,count);

            if(count==(n/3)+1) list.add(num);

            if(list.size()==2) break;
        }
        return list;
    }
}