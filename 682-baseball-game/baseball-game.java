class Solution {
    public int calPoints(String[] operations) {
       Stack<Integer> stack= new Stack<>();
       for(int i=0;i<operations.length;i++){
        String str=operations[i];
        if(str.equals("+")){
            int top=stack.pop();
            int second=stack.peek();
            stack.push(top);
            stack.push(top+second);
        }
        else if(str.equals("D")){
            stack.push(stack.peek()*2);
        }
        else if(str.equals("C")){
            stack.pop();
        }
        else{
            stack.push(Integer.parseInt(str));
        }
       }
       int sum=0;
       while(!stack.isEmpty()){
            sum+=stack.pop();
       }
       return sum;
    }
}