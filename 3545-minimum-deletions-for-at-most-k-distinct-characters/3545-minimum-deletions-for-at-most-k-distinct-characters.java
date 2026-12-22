class Solution {
    public int minDeletion(String s, int k) {
        
       char arr[]=new char[26];

        for(char ch:s.toCharArray()){
            arr[ch-'a']++;
        }
        
        int x=0;
        Arrays.sort(arr);
        for(int i=0;i<26-k;i++){
            x+=arr[i];
        }
        return x;
    }
}