class Solution {
    public int secondHighest(String s) {
        int arr[] = new int [10];
        for(char S:s.toCharArray()){
            int a =S-'0';
            if(a<=9)arr[a]++;

        }
        int c=0;
        for(int i=9;i>=0;i--){
          if(arr[i]>0)c++;
          if(c==2)return i;
        }
        return -1;
    }
}