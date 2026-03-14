public class sumofsubset {
    static void subset(int[]a,int n,int idx,int sum){
        if(idx>=n){
            System.out.println(sum);
            return;
        }
        //curr idx + sum(curr ans)
        subset(a,n,idx+1,sum+a[idx]);

        //curr ans
        subset(a,n,idx+1,sum);
    }
    public static void main(String[] args) {
        int[] a={2,4,5};
        subset(a,a.length,0,0);
    }
}
