public class QuickSortFull {
public static void main(String[] args) {
    int arr[]={3,4,2,1};
    findSort(arr,0,arr.length-1);
    for(int val:arr) System.out.print(val+" ");
}
public static void findSort(int[] arr,int left,int right){
    if(left==right) return;
    if(left<right){
        int j=findPartiotion(arr,left,right);
        findSort(arr, left, j-1);
        findSort(arr, j+1, right);
    }
}
public static int findPartiotion(int[] arr,int left,int right){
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
