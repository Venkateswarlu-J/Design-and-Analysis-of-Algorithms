public class FractionalKnap {
    public static void main(String[] args) {
        int weights[]={ 40,10,20,24};
        int profits[]={280,100,120,120};
        double ratio[]=new double[weights.length];
        for(int i=0;i<weights.length;i++){
            ratio[i]=profits[i]/weights[i];
        }
        int n=4;
        for(int i=0;i<n-1;i++){
            for(int j=i+1;j<n;j++){
                if(ratio[i]<ratio[j]){
                    double temp1=ratio[i];
                    ratio[i]=ratio[j];
                    ratio[j]=temp1;
                    int temp=weights[i];
                    weights[i]=weights[j];
                    weights[j]=temp;
                    temp=profits[i];
                    profits[i]=profits[j];
                    profits[j]=temp;
                }
            }
        }
        int capacity=60;
        double totValue=0;
        for(int i=0;i<n;i++){
            if(capacity-weights[i]>=0){
                capacity-=weights[i];
                totValue+=profits[i];
            }
            else{
                totValue+=profits[i]*((double)capacity/weights[i]);
                break;
            }
        }
        for(double r:ratio) System.out.print(r+" ");
        System.out.println("Max::"+totValue);
    }
}
