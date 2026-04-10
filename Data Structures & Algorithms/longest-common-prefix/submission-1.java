 class Solution {
    public String longestCommonPrefix(String[] strs) {

        String s = strs[0];

        for(int i = 1; i < strs.length; i++){

            String curr = strs[i];
            int j = 0;

            while(j < Math.min(s.length() ,curr.length() )
                  && s.charAt(j) == curr.charAt(j)){
                j++;
            }

            s = s.substring(0, j);

      if(s.length() == 0){
           return "";
}
        }

        return s;
    }
}