/**
 * Permission enum representing different access control operations.
 * Permissions can be combined to create flexible access control policies.
 */
public enum Permission {
    READ("Read data"),
    WRITE("Write data"),
    DELETE("Delete data"),
    UPDATE("Update data"),
    MANAGE_USERS("Manage users"),
    MANAGE_ROLES("Manage roles"),
    ADMIN("Full administrative access");

    private final String description;

    Permission(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return name() + " - " + description;
    }
}

