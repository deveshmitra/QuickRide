import java.util.*;

abstract class Ride{
    private String driverName;
    private String vehicleNumber;
    private double distance;

    protected Ride(String driverName,String vehicleNumber,double distance){
        this.driverName=driverName;
        this.vehicleNumber=vehicleNumber;
        this.distance=distance;
    }

    public String getDriverName(){
        return driverName;
    }
    public String getVehicleNumber(){
        return vehicleNumber;
    }
    public double getDistance(){
        return distance;
    }

    public abstract double calculateFare();
    public abstract double estimateTime();
}

class BikeRide extends Ride{
    public BikeRide(String driverName,String vehicleNumber,double distance){
        super(driverName,vehicleNumber,distance);
    }
    @Override
    public double calculateFare(){
        return getDistance() * 10;
    }

    @Override
    public double estimateTime(){
        return getDistance() *2;
    }

}

class CarRide extends Ride{
    public CarRide(String driverName,String vehicleNumber,double distance){
        super(driverName,vehicleNumber,distance);
    }
    @Override
    public double calculateFare(){
        return getDistance() * 20;
    }
    @Override
    public double estimateTime(){
        return getDistance() *1;
    }
}

class InvalidRideTypeException extends Exception{
    public InvalidRideTypeException(String msg){
        super(msg);
    }
}

public class RideSharing {
    private static final Random rand = new Random();
    
    private static final String[][]
    bikeDrivers = {
        {"Amit Sharma","GJ05-BK-1122"},
        {"Raj Patel","MH12-BK-3344"}
    };

    private static final String[][]
    carDrivers = {
        {"Ravi Verma","GJ05-CR-5566"},
        {"Suresh Mehta","MH12-CR-7788"}
    };

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try{
            System.out.println("=== Welcome to QuickRide ===");
            System.out.print("Bike or Car?:");
            String rideType = sc.nextLine().trim().toLowerCase();

            System.out.print("How far are you going (km): ");
            double dist = sc.nextDouble();

            if(dist <= 0){
                throw new IllegalArgumentException("Distance must be positve!");
            }

            Ride r;
            String bookingid = "RID" + (1000 + rand.nextInt(9000));

            if(rideType.equals("bike")){
                String[] d = bikeDrivers[rand.nextInt(bikeDrivers.length)];

                r= new BikeRide(d[0],d[1],dist);
            }
            else if(rideType.equals("car")){
                String[] d = carDrivers[rand.nextInt(carDrivers.length)];
                r= new CarRide(d[0],d[1],dist);
            }
            else{
                throw new InvalidRideTypeException("Oops! Only 'bike' or 'car' allowed.");
            }

            System.out.println("--- Ride Confirmed ---");
            System.out.println("BookingID : "+ bookingid);
            System.out.println("Driver Name : " + r.getDriverName());
            System.out.println("Vehicle Number : "+ r.getVehicleNumber());
            System.out.println("Distance : "+ r.getDistance() + " km");
            System.out.println("ETA : "+ r.estimateTime() + " mins");
            System.out.println("Fare :₹"+r.calculateFare());
            System.out.println("----------------------");
        } catch (InvalidRideTypeException e){
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e){
            System.out.println("Error: Invalid input, try again.");
        } 
    }
}