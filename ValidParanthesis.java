import java.util.*;

class ValidParanthesis {
    public boolean isValid(String s){
        Stack<Character> st=new Stack<>();
        for(char c:s.toCharArray()){
           if(c=='(' )st.push(')');
           else if(c=='{' ) st.push('}');
           else if(c=='[') st.push(']');
           else if(st.isEmpty() || st.pop()!=c) return false;
        }
        return st.isEmpty();
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        ValidParanthesis vp=new ValidParanthesis();
        System.out.println("Enter a string of brackets: ");
        String s= sc.nextLine();
        if(vp.isValid(s)){
            System.out.println("The string is a valid parenthesis.");
        }else{
            System.out.println("The string is not a valid parenthesis.");
        }
        sc.close();

    }
}