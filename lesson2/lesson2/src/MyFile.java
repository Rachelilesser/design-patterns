import java.util.Arrays;

public class MyFile extends Document {
    public String[] content; // התוכן של המסמך (שורות טקסט)

    // בנאי רגיל - מקבל שם, נתיב, ותוכן
    public MyFile(String name, String path, String[] content) {
        super(name, path); // שולח את השם והנתיב לאבא
        this.content = content;
        this.size = content.length; // הגודל הוא מספר השורות
    }

    // --- החלק הכי חשוב: בנאי ההעתקה ---
    public MyFile(MyFile other) {
        super(other); // קודם כל תעתיק את השם והנתיב בעזרת האבא

        // עכשיו נעתיק את התוכן (המערך)
        // אנחנו משתמשים ב-Arrays.copyOf כדי ליצור מערך *חדש* בזיכרון.
        // אם היינו כותבים just "this.content = other.content", הם היו מצביעים לאותו מקום!
        this.content = Arrays.copyOf(other.content, other.content.length);
    }

    // מימוש הפונקציה של השכפול
    @Override
    public Document createClone() {
        return new MyFile(this); // יוצר אובייקט חדש ושולח את "עצמו" להעתקה
    }

    // פונקציה פשוטה כדי שנראה מה יש בתוך המסמך
    public void print() {
        System.out.println("Document: " + name);
        System.out.println("Content: " + Arrays.toString(content));
        System.out.println("---------------------------");
    }
}