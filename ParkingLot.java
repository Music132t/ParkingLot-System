
public class ParkingLot
{
    private Car[] cars;
    private int count;
    
    public ParkingLot(int capacity)
    {
        cars = new Car[capacity];
        count = 0;
    }
    public void addCar(Car newCar)
    {
        if(count < cars.length)
        {
            cars[count] = newCar;
            count++;
            System.out.println("Car entery: "+newCar.getPlateNumber());
        }else
        {
            System.out.println("Parking Full!!");
        }
    }
    public void removeCar(String plateNumber)
    {
       boolean found = false;
       for(int i = 0; i < count; i++)
       {
           if (cars[i].getPlateNumber().equals(plateNumber))
           {
               for(int j =  i; j< count -1; j++)
               {
                   cars[j] = cars[j+1];
               }
               cars[count - 1] = null;
               count--;
               System.out.println("Car exit: "+ plateNumber);
               found = true;
               break;
           }
       }
       if(!found)
       {
           System.out.println("Car not Found!!");
       }
    }
    public void listCar()
    {
        System.out.println("Car in Parking Lot");
        for(int i = 0; i < count; i++)
        {
            System.out.println("-"+cars[i].getPlateNumber());
        }
    }
}
