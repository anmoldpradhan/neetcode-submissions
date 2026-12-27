class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int[] values=nums.clone();
        Arrays.sort(values);
        List<List<Integer>> result=new ArrayList<>();
        for(int i=0;i<values.length-2&&values[i]<=0;i++){
            if(i>0 && values[i]==values[i-1]) continue;
            int lo=i+1;
            int hi=values.length-1;
            while(lo<hi){
                long sum=(long) values[i]+values[lo]+values[hi];
                if(sum<0){
                    lo++;
                }
                else if(sum>0){
                    hi--;
                }
                else{
                    result.add(List.of(values[i],values[lo],values[hi]));
                    lo++;
                    hi--;
                    while(lo<hi&&values[lo]==values[lo-1]) lo++;
                }
            }
        }
        return result;
    }
}
