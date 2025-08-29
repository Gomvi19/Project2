//Sedan class is a child of Vehicle and will override its custom methods as well as adding a new attribute called hybrid that will change the behavior
//of one of the custom methods overridden in the parent class
public class Sedan extends Vehicle{
    public boolean hybrid;

    //Constructor
    public Sedan(String make, String model, int year, boolean hybrid)
    {
        super(make,model,year);
        this.hybrid=hybrid;
    }
    //Setter and getter
    public void setHybrid(boolean hybrid){
        this.hybrid = hybrid;
    }
    public boolean getHybrid(){
        return this.hybrid;
    }

    //Custom methods
    //if sedan is a hybrid then mpg is 30% higher
    public void Efficiency(double miles, double gallons){
        double mpg;
        if(hybrid){
            mpg = (miles/gallons)*(1+0.3); //30% efficiency added to the calculation
            System.out.printf("This %s's fuel efficiency is: %.2f miles to the gallon.%n", Model, mpg);
        }
        else {
            mpg = (miles / gallons); //if not a hybrid then no change is made
            System.out.printf("This %s's fuel efficiency is: %.2f miles to the gallon.%n", Model, mpg);
        }
    }
    //Overridden method to include new attribute
    public void updateInfo(String make, String model, int year, boolean hybrid) {
        this.Make = make;
        this.Model = model;
        this.Year = year;
        this.hybrid = hybrid;
        System.out.println(toString());
    }


    //toString
    public String toString(){
        if (hybrid){
            return super.toString() + "/is a hybrid" ;
        }
        else
            return super.toString() + "/is not a hybrid";
    }

}
