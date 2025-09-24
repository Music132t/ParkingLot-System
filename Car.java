import java.time.LocalTime;
import java.time.Duration;

public class Car
{
    private String plateNumber;
    private LocalTime entryTime;
    private LocalTime outTime;
    private double Fee;
    
    public Car()
    {
        
    }
    public Car(String pl,LocalTime eT,LocalTime oT)
    {
        plateNumber = pl;
        entryTime = eT;
        outTime =oT;
    }
    
    public String getPlateNumber()
    {
        return plateNumber;
    }
    public LocalTime getEntryTime()
    {
        return entryTime;
    }
    public LocalTime getOutTime()
    {
        return outTime;
    }
    
    public void setCar(String pl,LocalTime eT,LocalTime oT)
    {
        plateNumber = pl;
        entryTime = eT;
        outTime = oT;
    }
    public long calculateFee(double ratePerHours)
     {
         if(entryTime != null && outTime != null)
     {
         long hours = Duration.between(entryTime,outTime).toHours();
         if(hours == 0)
         {
             hours = 1;
         }
         return (long)(hours * ratePerHours);
     }
     return 0;
    }
}
