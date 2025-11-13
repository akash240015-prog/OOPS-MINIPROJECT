import java.util.HashSet;
import java.util.Set;

/**
 * Role class representing a role in the RBAC system.
 * Each role can have multiple permissions assigned dynamically.
 */
public class Role {
    private String roleName;
    private Set<Permission> permissions;
    private String description;

    /**
     * Constructor to create a new role.
     * 
     * @param roleName The name of the role
     * @param description Description of the role's purpose
     */
    public Role(String roleName, String description) {
        this.roleName = roleName;
        this.description = description;
        this.permissions = new HashSet<>();
    }

    /**
     * Add a permission to this role.
     * 
     * @param permission The permission to add
     * @return true if permission was added, false if already present
     */
    public boolean addPermission(Permission permission) {
        return permissions.add(permission);
    }

    /**
     * Remove a permission from this role.
     * 
     * @param permission The permission to remove
     * @return true if permission was removed, false if not present
     */
    public boolean removePermission(Permission permission) {
        return permissions.remove(permission);
    }

    /**
     * Check if this role has a specific permission.
     * 
     * @param permission The permission to check
     * @return true if role has the permission
     */
    public boolean hasPermission(Permission permission) {
        // ADMIN permission grants all permissions
        if (permissions.contains(Permission.ADMIN)) {
            return true;
        }
        return permissions.contains(permission);
    }

    /**
     * Get all permissions for this role.
     * 
     * @return A copy of the permissions set
     */
    public Set<Permission> getPermissions() {
        return new HashSet<>(permissions);
    }

    /**
     * Get the role name.
     * 
     * @return The role name
     */
    public String getRoleName() {
        return roleName;
    }

    /**
     * Get the role description.
     * 
     * @return The role description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Set the role description.
     * 
     * @param description New description
     */
    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return String.format("Role: %s - %s\nPermissions: %s", 
            roleName, description, permissions);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Role role = (Role) obj;
        return roleName != null && roleName.equals(role.roleName);
    }

    @Override
    public int hashCode() {
        return roleName != null ? roleName.hashCode() : 0;
    }
}

