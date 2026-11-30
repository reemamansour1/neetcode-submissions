class Solution {
    public boolean isAnagram(String s, String t) {

           // i can do sorting, n log n

        // i can do hashmaps then compare both hashamaps and put them in a string

        // i can do the array solution since we have 26 characters in lower case english


        if(s.length() != t.length()) return false;


        Map<Character, Integer> map1 = new HashMap<>();

         Map<Character, Integer> map2 = new HashMap<>();


         for(int i = 0; i<s.length(); i++){
            map1.put(s.charAt(i), map1.getOrDefault(s.charAt(i), 0)+ 1);
            map2.put(t.charAt(i), map2.getOrDefault(t.charAt(i), 0) + 1);

         }

         return map1.equals(map2);


        // i can do sorting, n log n

        // i can do hashmaps then compare both hashamaps and put them in a string

        

       


    }
}
