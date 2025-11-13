import java.util.*;

/**
 * RBACManager class - Main controller for the Role-Based Access Control system.
 * Manages users, roles, permissions, and enforces access control.
 */
public class RBACManager {
    private Map<String, User> users;
    private Map<String, Role> roles;
    private User currentUser;

    /**
     * Constructor to initialize the RBAC manager.
     */
    public RBACManager() {
        this.users = new HashMap<>();
        this.roles = new HashMap<>();
        this.currentUser = null;
        initializeDefaultRoles();
    }

    /**
     * Initialize default roles for the system.
     */
    private void initializeDefaultRoles() {
        // Admin role with all permissions
        Role admin = new Role("Admin", "Full system access");
        admin.addPermission(Permission.ADMIN);
        admin.addPermission(Permission.MANAGE_USERS);
        admin.addPermission(Permission.MANAGE_ROLES);
        roles.put("Admin", admin);

        // Manager role
        Role manager = new Role("Manager", "Can read, write, and update data");
        manager.addPermission(Permission.READ);
        manager.addPermission(Permission.WRITE);
        manager.addPermission(Permission.UPDATE);
        roles.put("Manager", manager);

        // Viewer role
        Role viewer = new Role("Viewer", "Read-only access");
        viewer.addPermission(Permission.READ);
        roles.put("Viewer", viewer);

        // Editor role
        Role editor = new Role("Editor", "Can read, write, and update");
        editor.addPermission(Permission.READ);
        editor.addPermission(Permission.WRITE);
        editor.addPermission(Permission.UPDATE);
        roles.put("Editor", editor);
    }

    /**
     * Create a new user (Admin only).
     * 
     * @param username The username
     * @param password The password
     * @return true if user was created successfully
     */
    public boolean createUser(String username, String password) {
        if (!hasPermission(Permission.MANAGE_USERS)) {
            System.out.println("❌ Access Denied: You don't have permission to create users.");
            return false;
        }

        if (users.containsKey(username)) {
            System.out.println("❌ User already exists: " + username);
            return false;
        }

        User user = new User(username, password);
        users.put(username, user);
        System.out.println("✅ User created successfully: " + username);
        return true;
    }

    /**
     * Create a new role (Admin only).
     * 
     * @param roleName The role name
     * @param description The role description
     * @return true if role was created successfully
     */
    public boolean createRole(String roleName, String description) {
        if (!hasPermission(Permission.MANAGE_ROLES)) {
            System.out.println("❌ Access Denied: You don't have permission to create roles.");
            return false;
        }

        if (roles.containsKey(roleName)) {
            System.out.println("❌ Role already exists: " + roleName);
            return false;
        }

        Role role = new Role(roleName, description);
        roles.put(roleName, role);
        System.out.println("✅ Role created successfully: " + roleName);
        return true;
    }

    /**
     * Add a permission to a role (Admin only).
     * 
     * @param roleName The role name
     * @param permission The permission to add
     * @return true if permission was added successfully
     */
    public boolean addPermissionToRole(String roleName, Permission permission) {
        if (!hasPermission(Permission.MANAGE_ROLES)) {
            System.out.println("❌ Access Denied: You don't have permission to modify roles.");
            return false;
        }

        Role role = roles.get(roleName);
        if (role == null) {
            System.out.println("❌ Role not found: " + roleName);
            return false;
        }

        if (role.addPermission(permission)) {
            System.out.println("✅ Permission " + permission + " added to role " + roleName);
            return true;
        } else {
            System.out.println("⚠️ Permission already exists in role " + roleName);
            return false;
        }
    }

    /**
     * Remove a permission from a role (Admin only).
     * 
     * @param roleName The role name
     * @param permission The permission to remove
     * @return true if permission was removed successfully
     */
    public boolean removePermissionFromRole(String roleName, Permission permission) {
        if (!hasPermission(Permission.MANAGE_ROLES)) {
            System.out.println("❌ Access Denied: You don't have permission to modify roles.");
            return false;
        }

        Role role = roles.get(roleName);
        if (role == null) {
            System.out.println("❌ Role not found: " + roleName);
            return false;
        }

        if (role.removePermission(permission)) {
            System.out.println("✅ Permission " + permission + " removed from role " + roleName);
            return true;
        } else {
            System.out.println("⚠️ Permission not found in role " + roleName);
            return false;
        }
    }

    /**
     * Assign a role to a user (Admin only).
     * 
     * @param username The username
     * @param roleName The role name to assign
     * @return true if role was assigned successfully
     */
    public boolean assignRoleToUser(String username, String roleName) {
        if (!hasPermission(Permission.MANAGE_USERS)) {
            System.out.println("❌ Access Denied: You don't have permission to assign roles.");
            return false;
        }

        User user = users.get(username);
        if (user == null) {
            System.out.println("❌ User not found: " + username);
            return false;
        }

        Role role = roles.get(roleName);
        if (role == null) {
            System.out.println("❌ Role not found: " + roleName);
            return false;
        }

        if (user.assignRole(role)) {
            System.out.println("✅ Role " + roleName + " assigned to user " + username);
            return true;
        } else {
            System.out.println("⚠️ User already has role " + roleName);
            return false;
        }
    }

    /**
     * Revoke a role from a user (Admin only).
     * 
     * @param username The username
     * @param roleName The role name to revoke
     * @return true if role was revoked successfully
     */
    public boolean revokeRoleFromUser(String username, String roleName) {
        if (!hasPermission(Permission.MANAGE_USERS)) {
            System.out.println("❌ Access Denied: You don't have permission to revoke roles.");
            return false;
        }

        User user = users.get(username);
        if (user == null) {
            System.out.println("❌ User not found: " + username);
            return false;
        }

        Role role = roles.get(roleName);
        if (role == null) {
            System.out.println("❌ Role not found: " + roleName);
            return false;
        }

        if (user.revokeRole(role)) {
            System.out.println("✅ Role " + roleName + " revoked from user " + username);
            return true;
        } else {
            System.out.println("⚠️ User does not have role " + roleName);
            return false;
        }
    }

    /**
     * Login a user.
     * 
     * @param username The username
     * @param password The password
     * @return true if login was successful
     */
    public boolean login(String username, String password) {
        User user = users.get(username);
        if (user == null) {
            System.out.println("❌ User not found: " + username);
            return false;
        }

        if (!user.isActive()) {
            System.out.println("❌ User account is inactive: " + username);
            return false;
        }

        if (user.authenticate(password)) {
            currentUser = user;
            System.out.println("✅ Login successful! Welcome, " + username);
            System.out.println("Your roles: " + getCurrentUserRoles());
            return true;
        } else {
            System.out.println("❌ Invalid password for user: " + username);
            return false;
        }
    }

    /**
     * Logout the current user.
     */
    public void logout() {
        if (currentUser != null) {
            System.out.println("👋 Logged out: " + currentUser.getUsername());
            currentUser = null;
        } else {
            System.out.println("⚠️ No user is currently logged in.");
        }
    }

    /**
     * Check if current user has a specific permission.
     * 
     * @param permission The permission to check
     * @return true if user has the permission
     */
    public boolean hasPermission(Permission permission) {
        if (currentUser == null) {
            return false;
        }
        return currentUser.hasPermission(permission);
    }

    /**
     * Enforce access control - check permission before allowing action.
     * 
     * @param permission The required permission
     * @return true if access is granted
     */
    public boolean checkAccess(Permission permission) {
        if (currentUser == null) {
            System.out.println("❌ Access Denied: Please login first.");
            return false;
        }

        if (hasPermission(permission)) {
            return true;
        } else {
            System.out.println("❌ Access Denied: You don't have permission: " + permission);
            return false;
        }
    }

    /**
     * Perform an action if user has permission.
     * 
     * @param permission The required permission
     * @param action The action description
     * @return true if action was performed
     */
    public boolean performAction(Permission permission, String action) {
        if (checkAccess(permission)) {
            System.out.println("✅ Action performed: " + action);
            return true;
        }
        return false;
    }

    /**
     * Get current logged-in user.
     * 
     * @return The current user, or null if not logged in
     */
    public User getCurrentUser() {
        return currentUser;
    }

    /**
     * Get all users (Admin only).
     * 
     * @return List of all users
     */
    public List<User> getAllUsers() {
        if (!hasPermission(Permission.MANAGE_USERS)) {
            System.out.println("❌ Access Denied: You don't have permission to view users.");
            return new ArrayList<>();
        }
        return new ArrayList<>(users.values());
    }

    /**
     * Get all roles (Admin only).
     * 
     * @return List of all roles
     */
    public List<Role> getAllRoles() {
        if (!hasPermission(Permission.MANAGE_ROLES)) {
            System.out.println("❌ Access Denied: You don't have permission to view roles.");
            return new ArrayList<>();
        }
        return new ArrayList<>(roles.values());
    }

    /**
     * Get roles of current user as string.
     * 
     * @return Comma-separated list of role names
     */
    public String getCurrentUserRoles() {
        if (currentUser == null) {
            return "None";
        }
        Set<Role> userRoles = currentUser.getRoles();
        if (userRoles.isEmpty()) {
            return "None";
        }
        StringBuilder sb = new StringBuilder();
        for (Role role : userRoles) {
            sb.append(role.getRoleName()).append(", ");
        }
        return sb.substring(0, sb.length() - 2);
    }

    /**
     * Display all users and their roles.
     */
    public void displayAllUsers() {
        if (!hasPermission(Permission.MANAGE_USERS)) {
            System.out.println("❌ Access Denied: You don't have permission to view users.");
            return;
        }

        System.out.println("\n=== All Users ===");
        if (users.isEmpty()) {
            System.out.println("No users found.");
            return;
        }

        for (User user : users.values()) {
            System.out.println("\n" + user.getUsername() + " (Active: " + user.isActive() + ")");
            Set<Role> userRoles = user.getRoles();
            if (userRoles.isEmpty()) {
                System.out.println("  Roles: None");
            } else {
                System.out.println("  Roles:");
                for (Role role : userRoles) {
                    System.out.println("    - " + role.getRoleName());
                }
            }
        }
    }

    /**
     * Display all roles and their permissions.
     */
    public void displayAllRoles() {
        if (!hasPermission(Permission.MANAGE_ROLES)) {
            System.out.println("❌ Access Denied: You don't have permission to view roles.");
            return;
        }

        System.out.println("\n=== All Roles ===");
        for (Role role : roles.values()) {
            System.out.println("\n" + role.getRoleName() + ": " + role.getDescription());
            Set<Permission> permissions = role.getPermissions();
            if (permissions.isEmpty()) {
                System.out.println("  Permissions: None");
            } else {
                System.out.println("  Permissions:");
                for (Permission perm : permissions) {
                    System.out.println("    - " + perm);
                }
            }
        }
    }

    /**
     * Create default admin user for initial setup.
     */
    public void createDefaultAdmin() {
        if (!users.containsKey("admin")) {
            User admin = new User("admin", "admin123");
            admin.assignRole(roles.get("Admin"));
            users.put("admin", admin);
            System.out.println("✅ Default admin user created (username: admin, password: admin123)");
        }
    }
}

