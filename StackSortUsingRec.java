import java.util.Stack;

public class StackSortUsingRec {
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<>();
        st.push(4);
        st.push(55);
        st.push(2);
        st.push(47);
        st.push(28);
        System.out.println("Before sorting ::");
        for(int ele:st) System.out.print(ele+" ");
        findStackSortUseRec(st);
        System.out.println();
        System.out.println("After sorting ::");
        for(int ele:st) System.out.print(ele+" ");
    }
    public static void findStackSortUseRec(Stack<Integer> st){
        if(!st.isEmpty()){
            int val=st.pop();
            findStackSortUseRec(st);
            insert(st,val);
        }
    }
    public static void insert(Stack<Integer> st,int val){
        if(st.isEmpty()||st.peek()<=val){
            st.push(val);
            return;
        }
        int temp=st.pop();
        insert(st,val);
        st.push(temp);
    }
}
