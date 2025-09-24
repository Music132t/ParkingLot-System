
import java.util.Scanner;
import java.time.LocalTime;
public class App
{
   public static void main(String[] args)
   {
       Scanner input = new Scanner(System.in);
       ParkingLot lot = new ParkingLot(100);
       
       System.out.print("Masukkan plat kereta: ");
        String plate = input.nextLine();

        System.out.print("Masukkan masa masuk (HH:mm): ");
        String entry = input.nextLine();
        LocalTime entryTime = LocalTime.parse(entry); 

        System.out.print("Masukkan masa keluar (HH:mm): ");
        String out = input.nextLine();
        LocalTime outTime = LocalTime.parse(out);

        
        Car c1 = new Car();
        c1.setCar(plate, entryTime, outTime);

    
        lot.addCar(c1);

        lot.listCar();

        
        long fee = c1.calculateFee(2.0); 
        System.out.println("Bayaran parking untuk " + plate + " = RM" + fee);
    
    }
}
