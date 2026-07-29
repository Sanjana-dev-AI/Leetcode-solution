class Solution {
    public int countCollisions(String dir) {
        int n=dir.length();
        int left=0;
        while(left<n &&  dir.charAt(left)=='L'){
            left++;
        }
        int right=n-1;
        while(right>= 0 && dir.charAt(right)== 'R'){
            right--;
        }
        int collisions=0;
        for(int i=left;i<= right;i++){
            char ch=dir.charAt(i);
            if(ch=='L'|| ch== 'R'){
                collisions++;
            }
        }
        return collisions;
    }
}