# Dynamic Role-Based Access Control (RBAC) System in Java

A comprehensive mini project demonstrating **Dynamic Role-Based Access Control** implementation using Java. This system allows creating users, assigning roles, defining permissions dynamically, and enforcing access control rules at runtime.

## 🎯 Project Overview

This RBAC system implements a complete access control mechanism where:
- **Admins** can manage users, roles, and permissions
- **Users** can login and perform actions based on their assigned roles
- **Permissions** are enforced dynamically at runtime
- **Roles** can be created and modified without code changes

## 🧠 Core Concepts Demonstrated

- **Object-Oriented Programming (OOP):** Classes for Users, Roles, and Permissions
- **Collections Framework:** Dynamic management using `HashMap`, `HashSet`, and `ArrayList`
- **Encapsulation & Abstraction:** Access control via method-level restrictions
- **Dynamic Role Management:** Add or modify roles and permissions at runtime
- **Access Control Enforcement:** Permission checking before allowing actions

## 📁 Project Structure

```
java/
├── Permission.java      # Enum defining all system permissions
├── Role.java            # Role class with dynamic permission management
├── User.java            # User class with role assignment and authentication
├── RBACManager.java     # Main controller for RBAC operations
├── RBACMain.java        # Interactive CLI application
├── web/                 # HTML/CSS/JS frontend prototype
│   ├── index.html
│   ├── styles.css
│   └── app.js
└── README.md            # This file
```

## 🔑 Key Components

### 1. **Permission Enum**
Defines all available permissions in the system:
- `READ` - Read data
- `WRITE` - Write data
- `DELETE` - Delete data
- `UPDATE` - Update data
- `MANAGE_USERS` - Manage users
- `MANAGE_ROLES` - Manage roles
- `ADMIN` - Full administrative access

### 2. **Role Class**
- Each role has a name, description, and set of permissions
- Permissions can be added/removed dynamically
- `ADMIN` permission grants all permissions automatically

### 3. **User Class**
- Users have username, password, and assigned roles
- Supports authentication
- Can have multiple roles assigned
- Permission checking across all assigned roles

### 4. **RBACManager Class**
Main controller that:
- Manages users and roles
- Enforces access control
- Provides admin operations
- Handles login/logout
- Initializes default roles (Admin, Manager, Viewer, Editor)

### 5. **RBACMain Class**
Interactive CLI application with menu-driven interface

### 6. **Web Frontend Prototype (`web/`)**
- `index.html` — dashboard layout for managing users, roles, and permissions
- `styles.css` — responsive styling with light/dark theme support
- `app.js` — in-browser state management that mimics RBAC operations

## 🚀 Getting Started

### Prerequisites
- Java JDK 8 or higher
- Command-line terminal

### Compilation

Compile all Java files:
```bash
cd java
javac *.java
```

### Running the Application

```bash
java RBACMain
```

## 📖 Usage Guide

### Default Admin Account
The system automatically creates a default admin user:
- **Username:** `admin`
- **Password:** `admin123`

### Main Menu Options

#### User Management (Admin Only)
1. **Create User** - Create a new user account
2. **Assign Role to User** - Assign a role to an existing user
3. **Revoke Role from User** - Remove a role from a user
4. **View All Users** - Display all users and their roles

#### Role Management (Admin Only)
5. **Create Role** - Create a new role with custom name and description
6. **Add Permission to Role** - Add a permission to an existing role
7. **Remove Permission from Role** - Remove a permission from a role
8. **View All Roles** - Display all roles and their permissions

#### Actions (Permission-Based)
9. **Read Data** - Requires `READ` permission
10. **Write Data** - Requires `WRITE` permission
11. **Update Data** - Requires `UPDATE` permission
12. **Delete Data** - Requires `DELETE` permission

#### System
13. **View My Permissions** - Display current user's roles and permissions
14. **Logout** - Log out from current session
15. **Exit** - Exit the application

## 💡 Example Workflow

### 1. Login as Admin
```
Username: admin
Password: admin123
```

### 2. Create a New User
```
Choose option: 1
Enter username: john
Enter password: password123
```

### 3. Create a Custom Role
```
Choose option: 5
Enter role name: Developer
Enter role description: Can read and write code
```

### 4. Add Permissions to Role
```
Choose option: 6
Enter role name: Developer
Enter permission number: 1 (READ)
Enter permission number: 2 (WRITE)
```

### 5. Assign Role to User
```
Choose option: 2
Enter username: john
Enter role name: Developer
```

### 6. Logout and Login as New User
```
Choose option: 14 (Logout)
Choose option: 1 (Login)
Username: john
Password: password123
```

### 7. Test Permissions
```
Choose option: 9 (Read Data) - ✅ Allowed
Choose option: 10 (Write Data) - ✅ Allowed
Choose option: 12 (Delete Data) - ❌ Access Denied
```

## 🌐 Web Frontend Dashboard

A modern HTML/CSS/JS dashboard is available under `java/web` for demos or as a starting point for integrating the Java backend.

### Preview Quickly
- Open `java/web/index.html` directly in a browser.
- The prototype stores data in the browser (no persistence) and ships with sample roles/users.
- Use the "Load Sample Data" button to populate the table instantly.

### Feature Highlights
- Login/logout simulation with activity feed
- Create roles with arbitrary permission combinations
- Create users and assign/revoke roles
- Live tables summarizing user → role → permission mapping
- Light/dark theme toggle, toast notifications, and editable workspace

### Hooking it to the Java Backend
1. **Expose APIs**: Wrap the Java RBAC manager with REST endpoints (e.g., using Spring Boot or Javalin). Suggested routes:
   - `POST /login`, `POST /logout`
   - `GET /users`, `POST /users`, `PATCH /users/{id}`
   - `GET /roles`, `POST /roles`, `PATCH /roles/{id}`
   - `POST /users/{id}/roles`, `DELETE /users/{id}/roles/{role}`
2. **Replace Mock Calls**: In `web/app.js`, swap the in-memory state with `fetch` calls to the new endpoints. Keep request/response payloads compatible with the structures already used in the Java classes (`User`, `Role`, `Permission`).
3. **Handle Sessions**: Store the session token/cookie from the backend and send it with each request. Remove the in-browser password checks once the server handles authentication.
4. **Deploy**: Use any static hosting (or bundle into the Java app with a template engine) and serve it alongside the backend API.

> **Tip:** The current Java code can be promoted to a REST API by adding a lightweight web framework while reusing the domain classes unchanged.

## 🎨 Default Roles

The system comes with pre-configured roles:

1. **Admin**
   - All permissions including `ADMIN`, `MANAGE_USERS`, `MANAGE_ROLES`

2. **Manager**
   - `READ`, `WRITE`, `UPDATE`

3. **Viewer**
   - `READ` only

4. **Editor**
   - `READ`, `WRITE`, `UPDATE`

## 🔒 Access Control Features

- **Permission Checking:** All actions check permissions before execution
- **Role-Based Access:** Users inherit permissions from their assigned roles
- **Multiple Roles:** Users can have multiple roles (permissions are combined)
- **Admin Override:** `ADMIN` permission grants all permissions
- **Dynamic Management:** Roles and permissions can be modified at runtime

## 🧪 Testing Scenarios

### Scenario 1: Create and Test Viewer Role
1. Login as admin
2. Create user "alice" with password "pass123"
3. Assign "Viewer" role to alice
4. Logout and login as alice
5. Try to read data → ✅ Allowed
6. Try to write data → ❌ Denied

### Scenario 2: Custom Role Creation
1. Login as admin
2. Create role "Moderator" with description "Can read and delete"
3. Add READ permission to Moderator
4. Add DELETE permission to Moderator
5. Create user "bob" and assign Moderator role
6. Login as bob and test permissions

### Scenario 3: Multiple Roles
1. Login as admin
2. Create user "charlie"
3. Assign both "Viewer" and "Editor" roles
4. Login as charlie
5. Check permissions → Should have READ, WRITE, UPDATE

## 📝 Implementation Notes

### Design Patterns Used
- **Single Responsibility Principle:** Each class has a clear purpose
- **Encapsulation:** Data is protected with private fields and public methods
- **Separation of Concerns:** RBACManager handles business logic, RBACMain handles UI

### Data Structures
- `HashMap<String, User>` - Fast user lookup by username
- `HashMap<String, Role>` - Fast role lookup by name
- `HashSet<Permission>` - Efficient permission storage and lookup
- `HashSet<Role>` - Efficient role storage for users

### Security Considerations
- ⚠️ **Note:** Passwords are stored in plain text for this mini project
- In production, use password hashing (bcrypt, Argon2, etc.)
- Consider implementing session management
- Add rate limiting for login attempts
- Implement audit logging for security events

## 🔮 Extensibility Ideas

1. **File I/O Persistence:** Save users, roles, and permissions to files
2. **Database Integration:** Use JDBC to store data in a database
3. **Password Hashing:** Implement secure password storage
4. **Session Management:** Add session tokens and expiration
5. **Audit Logging:** Log all access control events
6. **Role Hierarchy:** Implement role inheritance
7. **Time-Based Permissions:** Add time-based access control
8. **GUI Interface:** Create a Swing or JavaFX GUI
9. **REST API:** Expose RBAC functionality via REST endpoints
10. **Multi-tenancy:** Support multiple organizations/tenants

## 🐛 Error Handling

The system handles:
- Invalid login credentials
- Missing users/roles
- Duplicate user/role creation
- Permission denied scenarios
- Invalid menu options
- Inactive user accounts

## 📚 Learning Outcomes

After completing this project, you will understand:
- How RBAC systems work in practice
- Dynamic role and permission management
- Access control enforcement patterns
- Java Collections Framework usage
- Object-oriented design principles
- Interactive CLI application development

## 📄 License

This project is provided for educational purposes. Feel free to modify and extend it for learning.

## 👥 Author

Created as a mini project to demonstrate Dynamic Role-Based Access Control concepts in Java.

---

**Happy Coding! 🚀**

