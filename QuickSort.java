public class QuickSort {
    public static void main(String[] args) {
        int arr[]={3,4,2,5,4};
        int k=1;
        System.out.println(findTheKthSmallest(arr,0,arr.length-1,k));
    }
    public static int findTheKthSmallest(int arr[],int left,int right,int k){
        if(left==right){
            return arr[left];
        }
        if(left<right){
            int j=partition(arr,left,right,k);
            if(j==k-1) return arr[j];
            if(j<k) return findTheKthSmallest(arr, j+1, right, k);
            else return findTheKthSmallest(arr, left, j-1, k);
        }
        return -1;
    }
    public static int partition(int[] arr,int left,int right,int k){
        int pivot=arr[left];
        int i=left,j=right;
        while(i<j){
            while(i<arr.length-1&&arr[i]<=pivot) i++;
            while(j>0&&arr[j]>pivot) j--;
            if(i<j) interchange(arr,i,j);
            else break;
        }
        interchange(arr,left,j);
        return j;
    }
    public static void interchange(int[] arr,int i,int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
}
