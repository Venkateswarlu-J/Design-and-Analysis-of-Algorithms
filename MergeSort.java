public class MergeSort {
    public static void main(String[] args) {
        int array[]={9, 8, 7, 6, 5};
        System.out.println("Before sorted::");
        for(int ele:array) System.out.print(ele+" ");
        System.out.println();
        mergeSort(array,0,array.length-1);
        System.out.println("After sorted::");
        for(int ele:array) System.out.print(ele+" ");
        System.out.println();
    }   
    public static void mergeSort(int[] array,int left,int right){
        if(left<right){
            int mid=left+(right-left)/2;
            mergeSort(array, left, mid);
            mergeSort(array, mid+1, right);
            mergeEle(array,left,mid,right);
        }
    }
    public static void mergeEle(int[] array,int left,int mid,int right){
        int temp[]=new int[right+1];
        int ind=0;
        int st=left;
        int rest=mid+1;
        while(left<=mid&&rest<=right){
            if(array[left]<array[rest]){
                temp[ind++]=array[left];
                left++;
            }else{
                temp[ind++]=array[rest];
                rest++;
            }
        }
        if(left<=mid){
            for(int i=left;i<=mid;i++)   temp[ind++]=array[i];
        }
        else{
            for(int i=rest;i<=right;i++) temp[ind++]=array[i];
        }
        ind=0;
        for(int i=st;i<=right;i++) array[i]=temp[ind++];
    }
}
