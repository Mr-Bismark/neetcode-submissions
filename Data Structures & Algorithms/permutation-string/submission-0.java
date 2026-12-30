class Solution {
    public boolean checkInclusion(String s1, String s2) {
        
        char[] s1C = s1.toCharArray(); // {a, b}
        char[] s2C = s2.toCharArray(); // {l, e, c, a, b, e, e}
        Arrays.sort(s1C); // {a, b};

        for(int i = 0; i < s2C.length; i++){ // 0, 1, 2, 3, 4, 5, 6
            char[] cur = new char[s1C.length]; // { , }
            for(int j = 0;  j <  s1C.length && (j + i != s2C.length); j++){ // 0, 1
                cur[j] = s2C[(i + j)]; 
            }  // curr[] = s2C[];  cur = {c, a}
            Arrays.sort(cur); // a, c
            if(Arrays.equals(cur, s1C)){ // a c ! = a b
                return true;
            }
        }
        return false;
    }
}
