public class Car implements Vehicle {
    private String color;
public Car(String color){
    this.color=color;
}

   public void drive(){
       System.out.println("המכונית בצבע " + color + " נוסעת על 4 גלגלים.");
   }


}
