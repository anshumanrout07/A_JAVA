

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnect {

    public static Connection getConnection() {

        try {
            return DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/quiz_jdbc",
                    "root",
                    "anshu@05"
            );
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
