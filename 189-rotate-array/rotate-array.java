class Solution {
    public static void rev(int[] arr,int first,int last){
        while(first<last){
            int temp=arr[last];
            arr[last]=arr[first];
            arr[first]=temp;
            first++;
            last--;
        }
        
    }
    public void rotate(int[] arr, int k) {
        k=k%arr.length;
        // for(int i=0;i<nums.length;i++){
            rev(arr,0,arr.length-1);
            rev(arr,0,k-1);
            rev(arr,k,arr.length-1);
        // }
        
    }
}
