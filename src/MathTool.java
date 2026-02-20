public class MathTool {
    public static long factorialRecursice(int n){
        if (n==0 || n==1){
            return 1;
        }
        else{
            return n* factorialRecursice((n-1));
        }

    }
    public static long factorialIterative(int n){
        long result = 1;
        for (int i = 0; i < n; i++) {
            result *=i;

        }
        return result;
    }

}
