class KthSmallest{
    public static void main(String[] args) {
        int array[]={9, 8, 7, 6, 5};
        int k=2;
        System.out.println("The kth smallest element is ::"+findKthSmallest(array,k,0,array.length-1));
    }
    public static int findKthSmallest(int[] array,int k,int left,int right){
        if(left<=right){
            int j=quickSelect(array,left,right);
            if(j==k){
                System.out.println(array[j]);
                return array[j];
            }
            if(j>k){
                return findKthSmallest(array, k, left, j-1);
            }
            else return findKthSmallest(array, k, j+1, right);
        }
        return -1;
    }
    public static int quickSelect(int[] array,int left,int right){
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