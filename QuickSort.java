class QuickSort{
    public static void main(String[] args) {
        int array[]={9, 8, 7, 6, 5};
        System.out.println("Before sorted::");
        for(int ele:array) System.out.print(ele+" ");
        quickSort(array,0,array.length-1);
        System.out.println();
        System.out.println("After sorted::");
        for(int ele:array) System.out.print(ele+" ");
        System.out.println();
    }
    public static void quickSort(int[] array,int left,int right){
        if(left<=right){
            int j=quick(array,left,right);
            quickSort(array,left, j-1);
            quickSort(array,j+1, right);
        }
    }
    public static int quick(int[] array,int left,int right){
        int pivot=array[left];
        int i=left,j=right;
        while(i<j){
            while(i<=right&&array[i]<=pivot) i++;
            while(j>=left&&array[j]>pivot) j--;
            if(i<j) swap(array,i,j);
        }
        array[left]=array[j];
        array[j]=pivot;
        return j;
    }
    public static void swap(int[] array,int i,int j){
        int temp=array[i];
        array[i]=array[j];
        array[j]=temp;
    }
}