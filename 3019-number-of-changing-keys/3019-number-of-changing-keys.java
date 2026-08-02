class Solution {
    public int countKeyChanges(String s) {
       String m= s.toLowerCase();
        int n=m.length();
        int changeCount=0;
        int prev=m.charAt(0);
        for(int i=1;i<n;i++){
            int curr=m.charAt(i);
            if(prev!=curr){
               changeCount++;
            }
            prev=curr;
            

        }
        return  changeCount;
    }
}