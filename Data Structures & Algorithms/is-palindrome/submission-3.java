class Solution {
    public boolean isPalindrome(String s) {

        // Start at both ends.
        // Each side walks past anything that isn't a letter or number - SEPERATLY 
        // When both are on real characters, compare them, ignoring case.
        // If they're different, it's not a palindrome. If they match, step both inward and repeat

        
   
        int  l = 0; 
        int r = s.length() - 1;

        while(l <= r){
            while( l < r && !Character.isLetterOrDigit(s.charAt(l))) {
                l++;
            }
            while(l < r && !Character.isLetterOrDigit(s.charAt(r))){
                r--;
            }

            if(Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(r))) return false;
            l++;
            r--;
        }
        return true;
    }
}
