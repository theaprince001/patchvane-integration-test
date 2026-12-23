package fixtures.sprint6;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public final class UnsafeQueryFixture {
    public ResultSet findByName(Statement statement, String name) throws SQLException {
        return statement.executeQuery("SELECT * FROM users WHERE name = '" + name + "'");
    }
}
    // Added after webhook setup to trigger a supported synchronize event.
