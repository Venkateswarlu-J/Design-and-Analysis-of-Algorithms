    class KMP{
        public static void main(String[] args) {
            String text="ABAABAAA";
            String pattern="ABAAA";
            findKmp(text,pattern);
        }
        public static void findKmp(String text,String pattern){
            int lps[]=findLps(pattern);
            for(int pr:lps) System.out.print(pr+" ");
            int i=0;
            for(int ind=0;ind<text.length();ind++){
                if(text.charAt(ind)!=pattern.charAt(i)){
                    if(i!=0){
                        i=lps[i-1];
                        ind--;
                    }
                }
                else i++;
                if(i==pattern.length()){
                    System.out.println("found at the ::"+(ind-i+1));
                    ind-=i-1;
                    i=0;
                }
            }
        }
        public static int[] findLps(String str){
            int n=str.length();
            int lps[]=new int[n];
            int len=0;
            lps[0]=0;
            int ind=1;
            while(ind<n){
                if(str.charAt(ind)==str.charAt(len)) lps[ind++]=++len;
                else if(len!=0) len=lps[len-1];
                else lps[ind++]=0;
            }
            return lps;
        }
    }