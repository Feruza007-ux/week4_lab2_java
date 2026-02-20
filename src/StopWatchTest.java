public class StopWatchTest {
    public static void main(String[] args){
        StopWatch s = new StopWatch();
        int n= 1000000;
        int number = 20;
        s.start();
        for (int i = 0; i <n ; i++) {
            MathTool.factorialRecursice(number);

        }
        s.stop();
        long timeR = s.getElapsedTime();

        s.start();
        for (int i = 0; i < n; i++) {
            MathTool.factorialIterative(number);

        }
        s.stop();
        long timeI = s.getElapsedTime();
        System.out.println("Recursive time: "+timeR);
        System.out.println("Iterative time: "+timeI);
    }

}
