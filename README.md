# ApplyTrack

A full-stack web application to track internship applications in one place. Built with Java, Spring Boot and MySQL.

## Features

- Dashboard with total applications, interviews, selected and rejected counts
- Add internships (company, role, stipend, location, deadline, application link)
- Update application status: Applied, Under Review, Interview, Selected, Rejected
- Search by company or role, and filter by status
- Delete applications
- Data stored permanently in MySQL

## Tech Stack

- Java 21
- Spring Boot, Spring MVC, Spring Data JPA
- Thymeleaf
- MySQL
- HTML, CSS, Bootstrap 5
- Maven

## Screenshots

### Dashboard
![Dashboard](screenshots/home.png)

### Add Internship
![Add Internship](screenshots/add.png)

### Applications List
![Applications List](screenshots/list.png)

## Run Locally

1. Clone the repository
   ```
   git clone https://github.com/Jaideepthecoder/Applytrack.git
   cd Applytrack
   ```
2. Create a MySQL database named `applytrack`
   ```sql
   CREATE DATABASE applytrack;
   ```
3. Create a file named `secrets.properties` in the project root with your MySQL password
   ```
   spring.datasource.password=YOUR_PASSWORD
   ```
4. Run the application
   ```
   ./mvnw spring-boot:run
   ```
   On Windows PowerShell use `.\mvnw.cmd spring-boot:run`
5. Open `http://localhost:8080`

## Future Improvements

- Interview date and notes tracker
- Edit application details
- User login
- Deployment
- 