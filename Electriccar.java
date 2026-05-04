class vehicle{
    String brand;
    public vehicle(String brand){
        this.brand=brand; 
    }
    public void getbrand(){
        System.out.println(brand);
    }
}
class car extends vehicle{
   String fueltype;
   public car(String brand,String fueltype){
         super(brand);
         this.fueltype=fueltype;
   }
   public void getfueltype(){
     System.out.println(fueltype);
   }
}
public class Electriccar extends car{
    int battery;
    public Electriccar(String brand,String fueltype,int battery){
        super(brand,fueltype);
        this.battery=battery;
    }
    public void getbattery(){
        System.out.println(battery+"kwh");
    }
    public static void main(String[] args){
        Electriccar ob=new Electriccar("FORD","Electric",75);
        ob.getbrand();
        ob.getfueltype();
        ob.getbattery();
    }
}