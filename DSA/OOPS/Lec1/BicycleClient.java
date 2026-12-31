package DSA.OOPS.Lec1;

public class BicycleClient {
    public static void main(String args[]){
        // create objects
        Bicycle sportsBicycle = new Bicycle();
        System.out.println(sportsBicycle.gear);
        sportsBicycle.braking();

        // create a object 
        Bicycle touringBicycle = new Bicycle();
        System.out.println(touringBicycle.gear);
        touringBicycle.braking();
    }
    
}
