class Solution {
    public int firstUniqChar(String s) {

        char[] a = s.toCharArray();
        int count=0;

        for(int i=0; i<a.length; i++){
            for(int j=0; j<a.length; j++){
                if(a[i]==a[j]){
                    count++;
                    if(count==2){
                        break;
                    }
                    
                }
            
            }
            if(count==1){
                return i;

            }
            count=0;
        }
        return -1;    
    }
}