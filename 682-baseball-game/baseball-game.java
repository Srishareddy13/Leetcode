class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> stack=new Stack<>();
        for(int i=0;i<operations.length;i++){
            if(operations[i].equals("C")){
                stack.pop();
            }
            else if(operations[i].equals("D")){
                int temp=stack.peek();
                int top=temp*2;
                stack.push(top);
            }
            else if(operations[i].equals("+")){
                int n=stack.pop();
                int r=stack.peek();
                int top=n+r;
                stack.push(n);
                stack.push(top);
            }
            else{
                int num=Integer.parseInt(operations[i]);
                stack.push(num);
            }
        }
        int sum=0;
        for(int s:stack){
            sum+=s;
        }
        return sum;

    }
}