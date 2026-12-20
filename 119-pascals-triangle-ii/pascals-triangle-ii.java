class Solution {
    public List<Integer> getRow(int rowIndex) {
        return Ncr(rowIndex);
    }
    static List<Integer> Ncr(int n) {
        long ans=1;
        List<Integer>list=new ArrayList<>();
        list.add((int)ans);
        for(int i=1;i<=n;i++) {
            ans=ans*(n-i+1);
            ans=ans/(i);
            list.add((int)ans);
        }
        return list;
    }
}
