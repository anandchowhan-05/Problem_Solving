class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        int[] arr=new int[1000000];
        int k=0;
        for(int i=1;i<1000000;i++){
            if(i%a==0 || i%b==0 || i%c==0){
                arr[k++]=i;
            }
        }
        return arr[n-1];
    }
}