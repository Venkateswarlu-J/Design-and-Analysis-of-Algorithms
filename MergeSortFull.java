public class MergeSortFull {
    public static void main(String[] args) {
        int arr[]={4,3,25,2,1};
        mergeSort(arr,0,arr.length-1);
        for(int val:arr) System.out.print(val+" ");
    }
    public static void mergeSort(int[] arr,int left,int right){
        if(left<right){
            int mid=(left+right)/2;
            mergeSort(arr, left, mid);
            mergeSort(arr, mid+1, right);
            merge(arr,left,mid,right);
        }
    }
    public static void merge(int[] arr,int left,int mid,int right){
        int dummy[]=new int[arr.length];
        int i=left,j=mid+1,ind=left;
        while(i<=mid&&j<=right){
            if(arr[i]<=arr[j]) dummy[ind++]=arr[i++];
            else dummy[ind++]=arr[j++];
        }
        while(i<=mid) dummy[ind++]=arr[i++];
        while(j<=right) dummy[ind++]=arr[j++];
        for(int ini=left;ini<=right;ini++) arr[ini]=dummy[ini]; 
    }
}
