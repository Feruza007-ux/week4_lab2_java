import java.util.Random;
public class SensorTest {
    public static void main(String[] args){
        Sensor[] sensors = new Sensor[5];
        Random rand = new Random();
        double total = 0.0;
        for (int i = 0; i < sensors.length; i++) {
            double reading = rand.nextDouble()*120.0 - 60.0;
            sensors[i] = new Sensor("Location " + (i+1),reading);
            total += sensors[i].getReading();


        }
        double average = total/sensors.length;
        System.out.println("Average Temperature: "+average);
    }
}
