 

class Solution {
    public boolean checkInclusion(String s1, String s2) {

        HashMap<Character, Integer> map = new HashMap<>();

        for(char ch : s1.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int left = 0;
        int k = s1.length();

        for(int right = 0; right < s2.length(); right++){

            char ch = s2.charAt(right);

            if(map.containsKey(ch)){
                map.put(ch, map.get(ch) - 1);
            }

            
            if(right - left + 1 > k){
                char leftChar = s2.charAt(left);

                if(map.containsKey(leftChar)){
                    map.put(leftChar, map.get(leftChar) + 1);  
                }

                left++;
            }

            
            if(right - left + 1 == k){

                boolean flag = true;
                for(int val : map.values()){
                    if(val != 0){
                        flag = false;
                        break;
                    }
                }

                if(flag) return true;
            }
        }

        return false;
    }
}