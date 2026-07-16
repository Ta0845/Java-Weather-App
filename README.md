# Java Full-Stack Weather App

A full-stack weather application built with Java, Spring Boot, Angular, and REST APIs. The app lets users search for real-time weather information by city and view current conditions in a responsive interface.

## What is included

- Spring Boot backend with a weather endpoint
- Angular frontend with a city search UI
- DTOs, controller, service, and exception handling
- A starter project structure based on the README specification

## Project structure

```text
java-weather-app/
├── backend/
│   ├── src/main/java/com/thanvi/weatherapp/
│   │   ├── config/
│   │   ├── controller/
│   │   ├── dto/
│   │   ├── exception/
│   │   ├── service/
│   │   └── WeatherApplication.java
│   ├── src/main/resources/application.properties
│   └── pom.xml
├── frontend/
│   ├── src/app/
│   │   ├── app.component.ts
│   │   └── app.routes.ts
│   ├── package.json
│   └── angular.json
└── README.md
```

## Backend run

1. Install Java 17+ and Maven.
2. Set the environment variables:

```bash
export WEATHER_API_KEY="your-api-key"
export WEATHER_API_BASE_URL="https://api.openweathermap.org/data/2.5"
export DB_USERNAME="root"
export DB_PASSWORD=""
```

3. Start the backend:

```bash
cd backend
mvn spring-boot:run
```

The API will be available at http://localhost:8080/api/v1/weather/current?city=London&unit=metric

## Frontend run

1. Install Node.js and npm.
2. Install dependencies:

```bash
cd frontend
npm install
```

3. Start the app:

```bash
npm start
```

Then open http://localhost:4200

## Notes

- The current starter app uses the OpenWeather API as the backend provider.
- The project is intentionally minimal so it can be expanded into the full feature set described in the original README.
- This starter version includes a working backend endpoint and a basic Angular UI for weather search.

## Technologies Used

### Backend

* Java
* Spring Boot
* Spring Web
* Spring Data JPA
* Spring Validation
* REST APIs
* Jackson
* Maven

### Frontend

* Angular
* TypeScript
* HTML5
* CSS3
* Angular HttpClient
* Angular Reactive Forms
* Responsive Web Design

### Database

* MySQL

### Testing

* JUnit 5
* Mockito
* Spring Boot Test
* Jasmine
* Karma

### Development Tools

* Git
* GitHub
* Postman
* IntelliJ IDEA or Visual Studio Code
* Angular CLI
* Maven
* npm

## Application Architecture

The application follows a layered architecture to separate the user interface, business logic, external API communication, and database operations.

```text
User
  |
  v
Angular Frontend
  |
  | HTTP Request
  v
Spring Boot REST Controller
  |
  v
Service Layer
  |
  +--------------------+
  |                    |
  v                    v
Weather API Client   Repository Layer
  |                    |
  v                    v
External Weather API MySQL Database
```

### Frontend Layer

The Angular frontend handles user interaction, form validation, weather-data presentation, responsive design, and communication with the backend.

### Controller Layer

The Spring Boot controller receives HTTP requests, validates request parameters, calls the appropriate service methods, and returns structured responses.

### Service Layer

The service layer contains the application's business logic and coordinates communication between controllers, repositories, and the external weather API.

### API Client Layer

The API client sends requests to the external weather provider and converts JSON responses into Java objects.

### Repository Layer

The repository layer uses Spring Data JPA to store and retrieve favorite cities and recent searches from MySQL.

## Application Flow

```text
Enter City Name
      |
      v
Validate User Input
      |
      +---- Invalid ----> Display Validation Message
      |
      v
Send Request to Spring Boot API
      |
      v
Request Data from Weather Provider
      |
      +---- Failure ----> Display Error Message
      |
      v
Process JSON Response
      |
      v
Return Weather Data to Angular
      |
      v
Display Weather Information
```

## Project Structure

```text
java-weather-app/
├── backend/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/thanvi/weatherapp/
│   │   │   │   ├── client/
│   │   │   │   ├── config/
│   │   │   │   ├── controller/
│   │   │   │   ├── dto/
│   │   │   │   ├── entity/
│   │   │   │   ├── exception/
│   │   │   │   ├── repository/
│   │   │   │   ├── service/
│   │   │   │   └── WeatherApplication.java
│   │   │   └── resources/
│   │   │       └── application.properties
│   │   └── test/
│   │       └── java/com/thanvi/weatherapp/
│   └── pom.xml
│
├── frontend/
│   ├── src/
│   │   ├── app/
│   │   │   ├── components/
│   │   │   │   ├── city-search/
│   │   │   │   ├── current-weather/
│   │   │   │   ├── favorites/
│   │   │   │   └── search-history/
│   │   │   ├── models/
│   │   │   ├── services/
│   │   │   ├── app.component.ts
│   │   │   └── app.routes.ts
│   │   ├── assets/
│   │   └── styles.css
│   ├── angular.json
│   └── package.json
│
├── docs/
│   ├── architecture-diagram.png
│   ├── process-flow.png
│   ├── wireframes/
│   └── screenshots/
│
├── .gitignore
├── LICENSE
└── README.md
```

## REST API Endpoints

### Get Current Weather

```http
GET /api/v1/weather/current?city=New%20York&unit=metric
```

Example response:

```json
{
  "city": "New York",
  "country": "US",
  "temperature": 24.5,
  "feelsLike": 25.1,
  "minimumTemperature": 21.8,
  "maximumTemperature": 27.2,
  "condition": "Clouds",
  "description": "partly cloudy",
  "humidity": 68,
  "windSpeed": 4.2,
  "iconCode": "02d",
  "unit": "metric"
}
```

### Get Favorite Cities

```http
GET /api/v1/favorites
```

### Add a Favorite City

```http
POST /api/v1/favorites
Content-Type: application/json
```

Request body:

```json
{
  "city": "New York",
  "country": "US"
}
```

### Delete a Favorite City

```http
DELETE /api/v1/favorites/{id}
```

### Get Recent Searches

```http
GET /api/v1/search-history
```

### Clear Search History

```http
DELETE /api/v1/search-history
```

## Error Handling

The backend uses centralized exception handling to return consistent and understandable error responses.

Example:

```json
{
  "status": 404,
  "error": "City Not Found",
  "message": "Weather information could not be found for the requested city.",
  "path": "/api/v1/weather/current"
}
```

The application handles:

* Empty city names
* Invalid city names
* Unsupported temperature units
* External weather API failures
* Invalid or missing API credentials
* Duplicate favorite cities
* Database connection errors
* Unexpected server errors

## Prerequisites

Install the following before running the application:

* Java 17 or later
* Maven 3.9 or later
* Node.js 20 or later
* npm
* Angular CLI
* MySQL 8 or later
* Git
* A weather-service API key

Verify the installations:

```bash
java --version
mvn --version
node --version
npm --version
ng version
mysql --version
```

## Installation

### 1. Clone the Repository

```bash
git clone https://github.com/yourusername/java-weather-app.git
cd java-weather-app
```

Replace `yourusername` with your actual GitHub username.

### 2. Create the MySQL Database

Log in to MySQL:

```bash
mysql -u root -p
```

Create the database:

```sql
CREATE DATABASE weather_app;
```

### 3. Configure Environment Variables

Set the following environment variables before starting the backend:

```bash
export WEATHER_API_KEY="your-api-key"
export WEATHER_API_BASE_URL="your-weather-api-base-url"
export DB_USERNAME="your-database-username"
export DB_PASSWORD="your-database-password"
```

Do not commit API keys or database passwords to GitHub.

### 4. Configure Spring Boot

Add the following configuration to `backend/src/main/resources/application.properties`:

```properties
spring.application.name=java-weather-app

server.port=8080

spring.datasource.url=jdbc:mysql://localhost:3306/weather_app
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false

weather.api.key=${WEATHER_API_KEY}
weather.api.base-url=${WEATHER_API_BASE_URL}
```

### 5. Run the Backend

```bash
cd backend
mvn clean install
mvn spring-boot:run
```

The backend will run at:

```text
http://localhost:8080
```

### 6. Install Frontend Dependencies

Open another terminal:

```bash
cd frontend
npm install
```

### 7. Run the Angular Frontend

```bash
ng serve
```

The application will run at:

```text
http://localhost:4200
```

## Running Tests

### Backend Tests

```bash
cd backend
mvn test
```

Backend tests cover:

* Weather service behavior
* Controller responses
* City input validation
* External API integration
* Error handling
* Favorite-city operations
* Duplicate favorite prevention

### Frontend Tests

```bash
cd frontend
ng test
```

Frontend tests cover:

* Angular component creation
* Search-form validation
* HTTP service requests
* Weather-data rendering
* Loading states
* Error-message rendering
* Favorite-city interactions

## Responsive and Accessible Design

The user interface follows modern frontend development practices:

* Semantic HTML5 elements
* Responsive CSS layouts
* Mobile-friendly weather cards
* Form labels connected to their input fields
* Keyboard-accessible controls
* Visible focus indicators
* Alternative text for meaningful images
* Descriptive validation messages
* Clear loading and error states
* Accessible color contrast
* ARIA attributes where appropriate

## UI Artifacts

The `docs` folder contains supporting design materials.

### Wireframes

Wireframes are provided for:

* Weather search page
* Current-weather results
* Favorite-cities section
* Search-history section
* Mobile layout

### User Story

```text
As a user, I want to search for a city so that I can view its current weather conditions.
```

```text
As a user, I want to save favorite cities so that I can access their weather information quickly.
```

```text
As a mobile user, I want a responsive interface so that I can use the application on different screen sizes.
```

### Example Agile Sprint Plan

#### Sprint 1: Project Setup

* Initialize Spring Boot and Angular applications
* Configure frontend and backend communication
* Integrate the external weather API
* Build the initial search form

#### Sprint 2: Weather Functionality

* Create the current-weather endpoint
* Process JSON weather responses
* Display weather information in Angular
* Add loading and error states

#### Sprint 3: Persistence and UI

* Configure MySQL
* Implement favorite cities
* Implement recent searches
* Improve responsive and accessible design

#### Sprint 4: Testing and Documentation

* Add backend unit tests
* Add frontend unit tests
* Create architecture and process-flow diagrams
* Add project screenshots
* Complete technical documentation

## Security Practices

* API keys are stored in environment variables
* Database credentials are not hard-coded
* Secret configuration files are excluded from Git
* User input is validated before processing
* Error responses do not expose sensitive system information
* Cross-origin access is restricted to approved origins
* External dependencies should be reviewed and updated regularly

Recommended `.gitignore` entries:

```gitignore
# Environment variables
.env
*.env

# Spring Boot
target/
application-local.properties

# Angular
node_modules/
dist/
.angular/

# IDE files
.idea/
.vscode/
*.iml

# macOS
.DS_Store
```

## Development Checklist

* [ ] Create the Spring Boot backend
* [ ] Create the Angular frontend
* [ ] Connect Angular to Spring Boot
* [ ] Integrate a real-time weather API
* [ ] Implement city search
* [ ] Display current weather conditions
* [ ] Add Celsius and Fahrenheit selection
* [ ] Add input validation
* [ ] Add loading and error states
* [ ] Configure MySQL
* [ ] Implement favorite cities
* [ ] Implement recent searches
* [ ] Add responsive design
* [ ] Add accessibility improvements
* [ ] Add centralized exception handling
* [ ] Write JUnit and Mockito tests
* [ ] Write Angular component and service tests
* [ ] Add wireframes and process-flow diagrams
* [ ] Add application screenshots
* [ ] Deploy the completed application

Only mark a feature as complete after it has been implemented and tested.

## Future Enhancements

* Five-day weather forecast
* Hourly weather forecast
* Location-based weather detection
* Severe-weather alerts
* Interactive weather maps
* Dark-mode support
* User authentication with Spring Security
* Personalized user dashboards
* Caching to reduce external API calls
* Swagger/OpenAPI documentation
* Docker containerization
* CI/CD pipeline with GitHub Actions
* Deployment to AWS or Microsoft Azure
* Separate weather, favorites, and notification microservices

## What This Project Demonstrates

* Java application development
* Spring Boot development
* Angular and TypeScript development
* REST API design and integration
* Full-stack web development
* HTML5 and CSS3
* Responsive and accessible UI development
* Layered application architecture
* JSON data processing
* Third-party API integration
* Database integration with MySQL
* Unit testing with JUnit and Mockito
* Frontend testing with Jasmine and Karma
* Clean and maintainable code
* Git-based version control
* Agile planning and user stories

## Screenshots

Add screenshots after completing the corresponding application pages.

```markdown
![Weather Search Page](docs/screenshots/weather-search.png)

![Current Weather Results](docs/screenshots/current-weather.png)

![Favorite Cities](docs/screenshots/favorite-cities.png)

![Mobile View](docs/screenshots/mobile-view.png)
```

## Author

**Thanvi Ambala**

Bachelor of Science in Computer Science
Illinois State University, May 2026

* GitHub: `https://github.com/yourusername`
* LinkedIn: `https://www.linkedin.com/in/your-linkedin-profile`

## License

This project is intended for educational and portfolio purposes. You may add an MIT License if you want others to use, modify, or distribute the project.
