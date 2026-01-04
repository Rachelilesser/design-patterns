public class Motorcycle implements Vehicle{
   private int engine;
    public Motorcycle(int engine) { // הוספנו פרמטר
        this.engine = engine;
    }

    public void drive(){
       System.out.println(engine+"האופנוע נוסע עם מנוע בנפח");
   }
}
