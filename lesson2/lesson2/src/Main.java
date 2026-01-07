public class Main {
   public static void main(String[] args) {
      PizzaBuilder builder1=new PizzaBuilder();
      Director director=new Director(builder1);
     director.creatPizza();
      Pizza myPizza=builder1.getResult();
        System.out.println(myPizza);


        String[] text = {"Shalom", "World", "Java is fun"};
        MyFile originalDoc = new MyFile("Original.txt", "C:/Data", text);

        System.out.println("1. המצב בהתחלה:");
        originalDoc.print();

        // 2. יצירת שכפול (Clone)
        // אנחנו לא עושים new MyFile(...) אלא מבקשים מהמסמך לשכפל את עצמו
        MyFile copyDoc = (MyFile) originalDoc.createClone();

        // 3. שינוי ההעתק בלבד
        System.out.println("...משנה את ההעתק בלבד...");
        copyDoc.name = "Copy_Version.txt"; // משנים שם
        copyDoc.content[0] = "HI !!!";     // משנים את המילה הראשונה בתוכן

        // 4. בדיקה סופית
        System.out.println("\n--- התוצאות ---");

        System.out.print("ההעתק (צריך להיות עם השינוי):  ");
        copyDoc.print();

        System.out.print("המקור (צריך להישאר Shalom):    ");
        originalDoc.print();
    }
//
    }
