import java.util.*;
public class GenerateParenthesis {
    public static List<String> generate(int n){
        List<String> result = new ArrayList<>();
        backtrack(result, "", 0,0, n);
        return result;
    }
    public static void backtrack(List<String> result, String temp, int open , int close, int max ){
        if(temp.length() == max*2){
            result.add(temp);
            return;
        }
        if(open < max){
            backtrack(result, temp + "(", open+1, close, max);
        }
        if(close < open ){
            backtrack(result, temp + ")", open, close+1, max);
        }
    }
    public static void main(String[] args) {
        GenerateParenthesis gp = new GenerateParenthesis();
        List<String> Combinations = gp.generate(3);
        for(String s: Combinations){
            System.out.println(s);
        }
    }
}
