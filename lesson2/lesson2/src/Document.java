// abstract = אי אפשר ליצור "סתם מסמך". זה רק רעיון כללי.
public abstract class Document {
    public String name;  // שם המסמך
    public String path;  // איפה הוא שמור במחשב
    public int size;     // גודל המסמך

    // בנאי רגיל (כשיוצרים מסמך חדש לגמרי)
    public Document(String name, String path) {
        this.name = name;
        this.path = path;
    }

    // בנאי העתקה (כשמעתיקים ממסמך קיים)
    // אנחנו מקבלים מסמך אחר, ומעתיקים ממנו את הנתונים אלינו
    public Document(Document other) {
        if (other != null) {
            this.name = other.name;
            this.path = other.path;
            this.size = other.size;
        }
    }

    // פונקציה מופשטת - כל מי שיורש חייב להסביר איך הוא משתכפל
    public abstract Document createClone();
}