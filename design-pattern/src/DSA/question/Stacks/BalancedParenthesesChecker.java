package DSA.question.Stacks;

import java.util.Stack;
//Balanced Parentheses Checker
//Given an expression string, write a Java program to check whether the parentheses in
//the expression are balanced or not. The types of parentheses to consider are curly {}, square [], and round ().
//
//Hint: Using stacks for parsing and balancing symbols.
public class BalancedParenthesesChecker {
    public static boolean isBalanced(String expression) {
        Stack<Character> stack = new Stack<>();
        for(int i=0;i<expression.length();i++){

             char c = expression.charAt(i);
             if(c == '(' || c=='[' || c == '{') {
                 stack.push(c);
             } else if(c == ')' || c==']' || c == '}') {
                 if(stack.isEmpty()){
                     return  false;
                 }

                 char top= stack.pop();
                 System.out.println(top);

                 if(c==')' && top!='(' || c=='}' && top!='{'|| c==']' && top!='[') {
                     return  false;

                 }

             }
        }
        return  stack.isEmpty();
    }
    public static void main(String[] args) {
        String s = "({})";
        System.out.println(isBalanced(s));
    }
}
