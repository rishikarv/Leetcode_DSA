class Solution {
    public int maximumSum(int[] arr) {
        if(arr.length==1)return arr[0];
        int nodelete = arr[0];
        int onedelete = Integer.MIN_VALUE;
        int res = arr[0];
        for(int i=1;i<arr.length;i++){
            int prevnodelete = nodelete;
            int prevonedelete = onedelete;
            int v2;
            nodelete = Math.max(nodelete+arr[i],arr[i]);

            if(prevonedelete == Integer.MIN_VALUE){
                v2=arr[i];
            }
            else{
                v2=prevonedelete+arr[i];
            }
            onedelete = Math.max(v2,prevnodelete);

            res = Math.max(res,Math.max(onedelete,nodelete));
        }
        return res;
    }
}