import java.util.HashSet;
import java.util.Set;

/**
 * User class representing a user in the RBAC system.
 * Users can have multiple roles assigned to them.
 */
public class User {
    private String username;
    private String password;
    private Set<Role> roles;
    private boolean isActive;

    /**
     * Constructor to create a new user.
     * 
     * @param username The username
     * @param password The password (in production, this should be hashed)
     */
    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.roles = new HashSet<>();
        this.isActive = true;
    }

    /**
     * Authenticate the user by checking password.
     * 
     * @param password The password to verify
     * @return true if password matches and user is active
     */
    public boolean authenticate(String password) {
        return isActive && this.password.equals(password);
    }

    /**
     * Add a role to this user.
     * 
     * @param role The role to assign
     * @return true if role was added, false if already present
     */
    public boolean assignRole(Role role) {
        return roles.add(role);
    }

    /**
     * Remove a role from this user.
     * 
     * @param role The role to revoke
     * @return true if role was removed, false if not present
     */
    public boolean revokeRole(Role role) {
        return roles.remove(role);
    }

    /**
     * Check if user has a specific permission.
     * Checks all roles assigned to the user.
     * 
     * @param permission The permission to check
     * @return true if user has the permission through any role
     */
    public boolean hasPermission(Permission permission) {
        for (Role role : roles) {
            if (role.hasPermission(permission)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Check if user has a specific role.
     * 
     * @param roleName The role name to check
     * @return true if user has the role
     */
    public boolean hasRole(String roleName) {
        return roles.stream()
            .anyMatch(role -> role.getRoleName().equals(roleName));
    }

    /**
     * Get all roles assigned to this user.
     * 
     * @return A copy of the roles set
     */
    public Set<Role> getRoles() {
        return new HashSet<>(roles);
    }

    /**
     * Get the username.
     * 
     * @return The username
     */
    public String getUsername() {
        return username;
    }

    /**
     * Check if user is active.
     * 
     * @return true if user is active
     */
    public boolean isActive() {
        return isActive;
    }

    /**
     * Set user active status.
     * 
     * @param active The active status
     */
    public void setActive(boolean active) {
        this.isActive = active;
    }

    /**
     * Change user password.
     * 
     * @param oldPassword Current password
     * @param newPassword New password
     * @return true if password was changed successfully
     */
    public boolean changePassword(String oldPassword, String newPassword) {
        if (authenticate(oldPassword)) {
            this.password = newPassword;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format("User: %s (Active: %s)\nRoles: %s", 
            username, isActive, roles.size());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        User user = (User) obj;
        return username != null && username.equals(user.username);
    }

    @Override
    public int hashCode() {
        return username != null ? username.hashCode() : 0;
    }
}

