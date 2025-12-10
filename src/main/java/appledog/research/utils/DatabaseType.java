package appledog.research.utils;

public enum DatabaseType {
    ORACLE("oracle", "Oracle Database.", "oracle.jdbc.driver.OracleDriver"),
    MYSQL("mysql", "MySQL Database.", "com.mysql.jdbc.Driver"),
    POSTGRES("postgresql", "Postgres Database.", "org.postgresql.Driver"),
    SQLSERVER("sqlserver", "SQL Server Database.", "com.microsoft.sqlserver.jdbc.SQLServerDriver");

    private final String displayName;

    private final String description;

    private final String driverClassName;

    DatabaseType(final String displayName, final String description, final String driverClassName) {
        this.displayName = displayName;
        this.description = description;
        this.driverClassName = driverClassName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getDescription() {
        return description;
    }

    public String getDriverClassName() {
        return driverClassName;
    }

    public static DatabaseType fromDisplayName(final String displayName) {
        for (DatabaseType databaseType : values()) {
            if (databaseType.getDisplayName().equals(displayName)) {
                return databaseType;
            }
        }

        throw new IllegalArgumentException("Unknown DatabaseType: " + displayName);
    }
}
