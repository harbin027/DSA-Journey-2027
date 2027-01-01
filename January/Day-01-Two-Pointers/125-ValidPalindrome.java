class Solution {
    public boolean 125-ValidPalindrome(String s) {

        // if we use s=s.toLowerCase() it will create a new string which will change the 
        // time complexity from O(1) to O(n). So thats why we converted each character to lower case 
        // inside the loop.
        
        int left=0;
        int right=s.length()-1;
        
        while(left<right){
            
            char a = Character.toLowerCase(s.charAt(left));
            char b = Character.toLowerCase(s.charAt(right));
            
            if(!Character.isLetterOrDigit(a)){
                left++;
                continue;
            }

            if(!Character.isLetterOrDigit(b)){
                right--;
                continue;
            }
            
            if(a==b){
                left++;
                right--;
            }
            else{
                return false;
            }
        }
        return true;
    }
}