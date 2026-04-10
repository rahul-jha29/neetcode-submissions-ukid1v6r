 

class Solution {
    public int[] asteroidCollision(int[] asteroids) {

        Stack<Integer> s = new Stack<>();

        for(int num : asteroids){

            boolean destroyed = false;

            while(!s.isEmpty() && s.peek() > 0 && num < 0){

                int top = s.peek();

                if(Math.abs(top) < Math.abs(num)){
                    s.pop(); 
                }
                else if(Math.abs(top) == Math.abs(num)){
                    s.pop();
                    destroyed = true;
                    break;
                }
                else{
                    destroyed = true;  
                    break;
                }
            }

            if(!destroyed){
                s.push(num);
            }
        }

         
        int[] result = new int[s.size()];

        for(int i = result.length - 1; i >= 0; i--){
            result[i] = s.pop();
        }

        return result;
    }
}