import java.util.Scanner;
import java.util.Set;

/**
 * Main application class for the Dynamic RBAC System.
 * Provides an interactive CLI menu for managing users, roles, and permissions.
 */
public class RBACMain {
    private static RBACManager rbacManager;
    private static Scanner scanner;

    public static void main(String[] args) {
        rbacManager = new RBACManager();
        scanner = new Scanner(System.in);
        
        // Create default admin user
        rbacManager.createDefaultAdmin();
        
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║     Dynamic Role-Based Access Control (RBAC) System      ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        System.out.println();
        
        boolean running = true;
        while (running) {
            if (rbacManager.getCurrentUser() == null) {
                running = showLoginMenu();
            } else {
                running = showMainMenu();
            }
        }
        
        scanner.close();
        System.out.println("\n👋 Thank you for using the RBAC System!");
    }

    /**
     * Display login menu.
     */
    private static boolean showLoginMenu() {
        System.out.println("\n=== Login Menu ===");
        System.out.println("1. Login");
        System.out.println("2. Exit");
        System.out.print("Choose an option: ");
        
        int choice = getIntInput();
        
        switch (choice) {
            case 1:
                handleLogin();
                return true;
            case 2:
                return false;
            default:
                System.out.println("❌ Invalid option. Please try again.");
                return true;
        }
    }

    /**
     * Display main menu after login.
     */
    private static boolean showMainMenu() {
        User currentUser = rbacManager.getCurrentUser();
        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("║  Welcome, " + currentUser.getUsername() + 
            " (Roles: " + rbacManager.getCurrentUserRoles() + ")");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        
        System.out.println("\n=== Main Menu ===");
        System.out.println("--- User Management (Admin) ---");
        System.out.println("1. Create User");
        System.out.println("2. Assign Role to User");
        System.out.println("3. Revoke Role from User");
        System.out.println("4. View All Users");
        System.out.println("\n--- Role Management (Admin) ---");
        System.out.println("5. Create Role");
        System.out.println("6. Add Permission to Role");
        System.out.println("7. Remove Permission from Role");
        System.out.println("8. View All Roles");
        System.out.println("\n--- Actions (Based on Permissions) ---");
        System.out.println("9. Read Data");
        System.out.println("10. Write Data");
        System.out.println("11. Update Data");
        System.out.println("12. Delete Data");
        System.out.println("\n--- System ---");
        System.out.println("13. View My Permissions");
        System.out.println("14. Logout");
        System.out.println("15. Exit");
        System.out.print("\nChoose an option: ");
        
        int choice = getIntInput();
        
        switch (choice) {
            case 1:
                handleCreateUser();
                break;
            case 2:
                handleAssignRole();
                break;
            case 3:
                handleRevokeRole();
                break;
            case 4:
                rbacManager.displayAllUsers();
                break;
            case 5:
                handleCreateRole();
                break;
            case 6:
                handleAddPermission();
                break;
            case 7:
                handleRemovePermission();
                break;
            case 8:
                rbacManager.displayAllRoles();
                break;
            case 9:
                rbacManager.performAction(Permission.READ, "Reading data...");
                break;
            case 10:
                rbacManager.performAction(Permission.WRITE, "Writing data...");
                break;
            case 11:
                rbacManager.performAction(Permission.UPDATE, "Updating data...");
                break;
            case 12:
                rbacManager.performAction(Permission.DELETE, "Deleting data...");
                break;
            case 13:
                displayMyPermissions();
                break;
            case 14:
                rbacManager.logout();
                break;
            case 15:
                return false;
            default:
                System.out.println("❌ Invalid option. Please try again.");
        }
        return true;
    }

    /**
     * Handle user login.
     */
    private static void handleLogin() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        rbacManager.login(username, password);
    }

    /**
     * Handle creating a new user.
     */
    private static void handleCreateUser() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        rbacManager.createUser(username, password);
    }

    /**
     * Handle assigning a role to a user.
     */
    private static void handleAssignRole() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter role name: ");
        String roleName = scanner.nextLine();
        rbacManager.assignRoleToUser(username, roleName);
    }

    /**
     * Handle revoking a role from a user.
     */
    private static void handleRevokeRole() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter role name: ");
        String roleName = scanner.nextLine();
        rbacManager.revokeRoleFromUser(username, roleName);
    }

    /**
     * Handle creating a new role.
     */
    private static void handleCreateRole() {
        System.out.print("Enter role name: ");
        String roleName = scanner.nextLine();
        System.out.print("Enter role description: ");
        String description = scanner.nextLine();
        rbacManager.createRole(roleName, description);
    }

    /**
     * Handle adding a permission to a role.
     */
    private static void handleAddPermission() {
        System.out.print("Enter role name: ");
        String roleName = scanner.nextLine();
        System.out.println("Available permissions:");
        Permission[] permissions = Permission.values();
        for (int i = 0; i < permissions.length; i++) {
            System.out.println((i + 1) + ". " + permissions[i]);
        }
        System.out.print("Enter permission number: ");
        int permIndex = getIntInput() - 1;
        if (permIndex >= 0 && permIndex < permissions.length) {
            rbacManager.addPermissionToRole(roleName, permissions[permIndex]);
        } else {
            System.out.println("❌ Invalid permission number.");
        }
    }

    /**
     * Handle removing a permission from a role.
     */
    private static void handleRemovePermission() {
        System.out.print("Enter role name: ");
        String roleName = scanner.nextLine();
        System.out.println("Available permissions:");
        Permission[] permissions = Permission.values();
        for (int i = 0; i < permissions.length; i++) {
            System.out.println((i + 1) + ". " + permissions[i]);
        }
        System.out.print("Enter permission number: ");
        int permIndex = getIntInput() - 1;
        if (permIndex >= 0 && permIndex < permissions.length) {
            rbacManager.removePermissionFromRole(roleName, permissions[permIndex]);
        } else {
            System.out.println("❌ Invalid permission number.");
        }
    }

    /**
     * Display current user's permissions.
     */
    private static void displayMyPermissions() {
        User currentUser = rbacManager.getCurrentUser();
        if (currentUser == null) {
            System.out.println("❌ No user logged in.");
            return;
        }

        System.out.println("\n=== Your Permissions ===");
        System.out.println("Username: " + currentUser.getUsername());
        System.out.println("Roles: " + rbacManager.getCurrentUserRoles());
        System.out.println("\nPermissions:");
        
        Set<Role> roles = currentUser.getRoles();
        Set<Permission> allPermissions = new java.util.HashSet<>();
        
        for (Role role : roles) {
            allPermissions.addAll(role.getPermissions());
        }
        
        if (allPermissions.isEmpty()) {
            System.out.println("  None");
        } else {
            for (Permission perm : allPermissions) {
                System.out.println("  ✅ " + perm);
            }
        }
    }

    /**
     * Get integer input from user.
     */
    private static int getIntInput() {
        try {
            int input = Integer.parseInt(scanner.nextLine());
            return input;
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}

