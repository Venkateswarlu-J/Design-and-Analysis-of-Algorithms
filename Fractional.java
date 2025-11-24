public class Fractional {
    public static void main(String[] args) {
        int weights[]={4,8};
        int profits[]={40,10};
        int capacity=2;
        findFractional(weights,profits,capacity);
    }
    public static void findFractional(int[] weights,int[] profits,int capacity){
        int n=weights.length;
        double res=0;
        double ratio[]=new double[n];
        for(int ind=0;ind<n;ind++) ratio[ind]=(double)profits[ind]/weights[ind];
        for(int ind=0;ind<n;ind++){
            for(int j=0;j<n-ind-1;j++){
                if(ratio[j]<ratio[j+1]){
                    double temp=ratio[j];
                    ratio[j]=ratio[j+1];
                    ratio[j+1]=temp;
                    swap(weights,j,j+1);
                    swap(profits,j,j+1);
                }
            }
        }
        for(int ind=0;ind<n;ind++) System.out.println(ratio[ind]+" "+weights[ind]+" "+profits[ind]);
        // int mark[]=new int[n];
        int ind=0;
        while(capacity!=0&&ind<n){
            if(capacity>weights[ind]){
                res+=profits[ind];
                capacity-=weights[ind];
            }
            else{
                res+=(capacity/(double)weights[ind])*profits[ind];
                break;
            }
            ind++;
        }
        System.out.println("The max profit::"+res);

    }
    public static void swap(int[] arr,int i,int j){
        int temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
}
