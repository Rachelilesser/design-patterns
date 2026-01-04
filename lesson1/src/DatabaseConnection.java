import static java.lang.Thread.sleep;
public  class DatabaseConnection {
    private static DatabaseConnection databaseConnection;
    private DatabaseConnection(){
        System.out.println("...מתחיל חיבור לשרת SQL (פעולה כבדה)...");
        try {
          Thread.sleep(2000);
        }
        catch (InterruptedException e){
            e.printStackTrace();
        }
        System.out.println("!!! החיבור הצליח - המערכת מחוברת !!!");
    }


public static DatabaseConnection getdatabaseConnection()
{
    synchronized (DatabaseConnection.class) {
        if (DatabaseConnection.databaseConnection == null) {
            databaseConnection = new DatabaseConnection();

        } else if (DatabaseConnection.databaseConnection != null) {
            System.out.println("מחובר כבר");

        }
        return databaseConnection;


    }

    }
}