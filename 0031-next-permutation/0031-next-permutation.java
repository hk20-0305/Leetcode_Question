class Solution {
    public void nextPermutation(int[] nums) {
        int n =nums.length;
        int g=-1;
        for(int i=n-1;i>0;i--){
            if(nums[i]>nums[i-1]){
                g=i-1;
                break;
            }
        }

        if(g==-1){
            rev(nums,0,n-1);
            return;
        }
        int s=-1;
        for(int i=n-1;i>g;i--){
            if(nums[i]>nums[g]){
                s=i;
                break;
            }
        }

        swap(nums,g,s);
        rev(nums,g+1,n-1);

    }

    public void swap(int[] nums,int i,int j){
        int t=nums[i];
        nums[i]=nums[j];
        nums[j]=t;
    }

    public void rev(int[] nums,int x,int y){

        while(x<=y){
            int t=nums[x];
            nums[x]=nums[y];
            nums[y]=t;
            x++;
            y--;
        }
    }
}