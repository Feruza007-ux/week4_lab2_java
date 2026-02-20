public class StepCounterTest {
    public static void main( String[] args){
        StepCounter n1 = new StepCounter();
        StepCounter n2=new StepCounter();

        n1.walk(500);
        System.out.println("First person individual steps: " + n1.getIndividualSteps());
        System.out.println("Global steps: "+ StepCounter.getTotalStepsAllUsers());

        n2.walk(700);
        System.out.println("Second person individual steps: " + n2.getIndividualSteps());
        System.out.println("Global steps: "+ StepCounter.getTotalStepsAllUsers());

        StepCounter.resetGlobalSteps();
        System.out.println("Global steps after reset: "+ StepCounter.getTotalStepsAllUsers());

    }
}
