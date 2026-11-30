class Solution {
    public boolean isAnagram(String s, String t) {

           // i can do sorting, n log n

        // i can do hashmaps then compare both hashamaps and put them in a string

        // i can do the array solution since we have 26 characters in lower case english


        if(s.length() != t.length()) return false;


        int[] count = new int[26];

        for(int i = 0; i<s.length(); i++){
            count[s.charAt(i) - 'a']++;
            count[t.charAt(i) - 'a']--;
        }

        for(int i : count){
            if(i != 0){
                return false;
            }
        }

        return true;


       
        

       


    }
}
