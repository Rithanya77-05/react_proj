# Login Dashboard Application

A beginner full-stack web application developed using **React.js, Spring Boot, Java and MySQL**. The application allows users to log in using their registered email and password.

## 1. Technologies Used

### Frontend
- React.js
- JavaScript
- HTML
- CSS
- Vite

### Backend
- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security
- BCrypt Password Encoder

### Database
- MySQL 8.0.46
- MySQL Workbench

### Development Tools
- IntelliJ IDEA
- Visual Studio Code
- Postman
- Git and GitHub

## 2. Features Implemented

- Created a Spring Boot backend application.
- Connected Spring Boot with MySQL.
- Created a User entity to represent the users table.
- Created UserRepository using JpaRepository.
- Implemented user registration API.
- Implemented user login API.
- Used BCrypt to encrypt passwords before storing them.
- Verified passwords during login using PasswordEncoder.
- Configured CORS to connect React with Spring Boot.
- Created a React login page.
- Connected the React frontend with the backend using fetch().
- Displayed the dashboard after successful login.
- Displayed error messages for unsuccessful login attempts.

## 3. Backend APIs

| HTTP Method | Endpoint | Purpose |
|---|---|---|
| POST | `/register` | Register a new user |
| POST | `/login` | Verify user login |
| GET | `/dashboard` | Return dashboard information |
| GET | `/hello` | Return welcome message |
| GET | `/search?name=value` | Search using request parameter |
| GET | `/student/{id}` | Retrieve student details using path variable |

## 4. Concepts Learned

### Spring Boot
- `@RestController`
- `@GetMapping`
- `@PostMapping`
- `@RequestBody`
- `@PathVariable`
- `@RequestParam`
- `@Entity`
- `@Id`
- `@GeneratedValue`
- `@Autowired`
- `JpaRepository`

### React
- Components
- `useState`
- Controlled inputs
- `onChange`
- `onClick`
- `fetch()`
- API integration

### Database
- Database creation
- Table creation using JPA
- Insert and retrieve user records
- MySQL connection configuration

### Security
- Password encryption using BCrypt
- Password verification using `matches()`
- Basic CORS configuration

## 5. Application Flow

1. User enters email and password in the React login page.
2. React sends the details to the Spring Boot `/login` API.
3. Spring Boot checks whether the email exists in MySQL.
4. BCrypt verifies the entered password.
5. The backend returns the login result.
6. React displays the dashboard if login is successful.

## 6. Running the Application

### Backend
Run the Spring Boot application from IntelliJ IDEA.

Backend URL: `http://localhost:8080`

### Frontend
Open the frontend folder in VS Code and execute:

```bash
npm install
npm run dev
```

Frontend URL: `http://localhost:5173`

## 7. Current Project Status

**Completed:**
- Basic frontend and backend setup.
- MySQL database connection.
- Registration and login APIs.
- Password encryption.
- React and Spring Boot integration.
- Basic login dashboard.

**Pending Improvements:**
- Separate Service layer.
- Complete CRUD operations.
- React registration page.
- React Router.
- Form validation.
- Proper Spring Security authentication.
- JWT authentication.
- Protected dashboard routes.
- Logout functionality.
- Dynamic dashboard data.

## 8. Future Scope

The application will be improved by implementing JWT-based authentication, protected routes, complete CRUD operations, user profile management and a more interactive dashboard.
