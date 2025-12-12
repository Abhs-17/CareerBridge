# CareerBridge

CareerBridge is a comprehensive Job Posting and Application Platform designed to seamlessly connect employers with job seekers. Built with modern Java technologies, it provides a robust and user-friendly interface for managing the entire recruitment lifecycle.

## 🚀 Features

*   **User Authentication & Authorization**: Secure registration and login for Candidates, Companies, and Administrators. Role-based access control (RBAC) ensures data security.
*   **Job Management**:
    *   **Employers**: Post new job openings, manage existing listings, and view applications.
    *   **Candidates**: Browse job listings, view detailed descriptions, and apply for positions.
*   **Application System**: Streamlined application process for candidates to track their job applications.
*   **Admin Dashboard**: Centralized control panel for administrators to oversee platform activity.
*   **Responsive Design**: Built with Thymeleaf and CSS to fully support desktop and mobile devices.

## 🛠️ Technology Stack

*   **Core**: Java 21, Spring Boot 3.3.5
*   **Web**: Spring Web MVC, Thymeleaf
*   **Database**: MySQL, Spring Data JPA
*   **Security**: Spring Security 6
*   **Documentation**: SpringDoc OpenAPI (Swagger UI)
*   **Productivity**: Lombok, Spring Boot DevTools

## 📋 Prerequisites

Before you begin, ensure you have the following installed:

*   [Java Development Kit (JDK) 21](https://www.oracle.com/java/technologies/downloads/#java21)
*   [Maven](https://maven.apache.org/download.cgi)
*   [MySQL Server](https://dev.mysql.com/downloads/mysql/)

## ⚙️ Installation & Setup

1.  **Clone the Repository**

    ```bash
    git clone https://github.com/your-username/CareerBridge.git
    cd CareerBridge
    ```

2.  **Configure Database**

    *   Create a MySQL database named `careerbridge_db` (or update `application.properties` to match your existing database).
    *   Update `src/main/resources/application.properties` with your database credentials:

    ```properties
    spring.datasource.url=jdbc:mysql://localhost:3306/careerbridge_db?createDatabaseIfNotExist=true
    spring.datasource.username=YOUR_USERNAME
    spring.datasource.password=YOUR_PASSWORD
    ```

3.  **Build the Project**

    ```bash
    mvn clean install
    ```

4.  **Run the Application**

    ```bash
    mvn spring-boot:run
    ```

    The application will start on `http://localhost:8080`.

## 📖 Usage

1.  **Access the Application**: Open your browser and navigate to `http://localhost:8080`.
2.  **Register**: Create an account as a Candidate or Employer.
3.  **Explore**:
    *   **Candidates**: Browse jobs on the homepage.
    *   **Employers**: Post your first job from the dashboard.
4.  **API Documentation**: Explore the REST APIs via Swagger UI at `http://localhost:8080/swagger-ui.html`.

## 🤝 Contributing

Contributions are welcome! Please follow these steps:

1.  Fork the repository.
2.  Create a feature branch (`git checkout -b feature/NewFeature`).
3.  Commit your changes (`git commit -m 'Add some NewFeature'`).
4.  Push to the branch (`git push origin feature/NewFeature`).
5.  Open a Pull Request.

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 📸 Screenshots

### Logo
![CareerBridge Logo](src/main/resources/static/images/logo.png)

### User Interface
| | |
|:-------------------------:|:-------------------------:|
| **Admin Dashboard** <br> ![Admin Dashboard](src/main/resources/static/images/screenshots/admin_dashboard.png) | **Job Creation** <br> ![Job Creation](src/main/resources/static/images/screenshots/job_creation.png) |
| **Application Form** <br> ![Application Form](src/main/resources/static/images/screenshots/application_form.png) | **Login** <br> ![Login](src/main/resources/static/images/screenshots/login.png) |
| **Registration** <br> ![Registration](src/main/resources/static/images/screenshots/registration.png) | |
