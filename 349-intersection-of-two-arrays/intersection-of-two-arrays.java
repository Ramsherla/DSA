class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        // int arr[]=new int[];
        // int len=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        HashSet<Integer> set=new HashSet<>();
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=0;i<nums1.length;i++){
            map.put(nums1[i],map.getOrDefault(nums1[i],0)+1);

        }
        for(int a:nums2){
            set.add(a);
        }

        for(int x:set){
            if(map.containsKey(x)){
                list.add(x);
            }




        }
        int i=0;
        int arr[]=new int[list.size()];
        for(int x:list){
            arr[i++]=x;
        }
        return arr;
        
    }
}