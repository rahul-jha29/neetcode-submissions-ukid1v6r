 

class Solution {
    public int calPoints(String[] operations) {

        Stack<Integer> s = new Stack<>();

        for(int i = 0; i < operations.length; i++){

            String op = operations[i];

            if(op.equals("+")){
                int top = s.pop();
                int top1 = s.peek();
                s.push(top);
                s.push(top + top1);
            }

            else if(op.equals("C")){
                s.pop();
            }

            else if(op.equals("D")){
                int x = s.peek();
                s.push(2 * x);
            }

            else{
                s.push(Integer.parseInt(op));
            }
        }

        int sum = 0;

        for(int num : s){
            sum += num;
        }

        return sum;
    }
}