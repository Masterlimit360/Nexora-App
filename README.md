# Nexora - Job Matching & Internship Platform

A comprehensive job matching and internship platform that connects people with opportunities based on their portfolio and provides mentorship and skill learning features.

## Features

### 🎯 Core Features
- **Job Matching**: Find jobs based on skills and portfolio
- **Internship Opportunities**: Discover and apply to internships
- **Portfolio Management**: Showcase your work and projects
- **Mentorship System**: Connect with experienced professionals
- **Skill Learning**: Access free and paid courses
- **Application Tracking**: Monitor your job applications

### 👥 User Roles
- **Job Seekers**: Browse jobs, apply, and manage applications
- **Employers**: Post jobs and manage applications
- **Mentors**: Offer guidance and mentorship
- **Students**: Access learning resources and internships

## Tech Stack

### Backend
- **Java 17** with Spring Boot 3.2.0
- **PostgreSQL** database
- **JPA/Hibernate** for data persistence
- **RESTful APIs** with proper error handling
- **Custom password encryption** for security

### Frontend
- **React Native** with Expo
- **React Navigation** for routing
- **Expo Linear Gradient** for UI components
- **AsyncStorage** for local data persistence
- **Vector Icons** for consistent iconography

## Project Structure

```
Nexora App/
├── Nexora-Backend/          # Spring Boot Backend
│   ├── src/main/java/com/nexora/backend/
│   │   ├── model/           # Entity models
│   │   ├── repository/      # Data access layer
│   │   ├── service/         # Business logic
│   │   ├── controller/      # REST APIs
│   │   ├── dto/            # Data transfer objects
│   │   ├── config/         # Configuration
│   │   └── util/           # Utilities
│   └── src/main/resources/
│       └── application.properties
└── Nexora-main/             # React Native Frontend
    ├── Screens/            # App screens
    ├── assets/             # Images and resources
    └── App.js              # Main app component
```

## Database Schema

### Core Entities
- **Users**: Job seekers, employers, mentors
- **Jobs**: Job postings with detailed information
- **Applications**: Job applications with status tracking
- **Mentorships**: Mentor-mentee relationships
- **Courses**: Learning resources and skills

## Setup Instructions

### Prerequisites
- Java 17 or higher
- Node.js 16 or higher
- PostgreSQL 12 or higher
- Expo CLI (`npm install -g expo-cli`)

### Backend Setup

1. **Database Setup**
   ```sql
   CREATE DATABASE "Nexora";
   CREATE USER postgres WITH PASSWORD 'peacemaker360';
   GRANT ALL PRIVILEGES ON DATABASE "Nexora" TO postgres;
   ```

2. **Configure Database**
   - The `application.properties` is already configured with:
     - URL: `jdbc:postgresql://localhost:5432/Nexora`
     - Username: `postgres`
     - Password: `peacemaker360`

3. **Run Backend**
   ```bash
   cd Nexora-Backend
   ./mvnw spring-boot:run
   ```
   The backend will start on `http://localhost:8080`

### Frontend Setup

1. **Install Dependencies**
   ```bash
   cd Nexora-main
   npm install
   ```

2. **Start Development Server**
   ```bash
   npm start
   ```

3. **Run on Device/Simulator**
   - Install Expo Go app on your device
   - Scan the QR code from the terminal
   - Or press `a` for Android or `i` for iOS simulator

## API Endpoints

### Authentication
- `POST /api/users/register` - User registration
- `POST /api/users/login` - User login

### Jobs
- `GET /api/jobs` - Get all jobs
- `GET /api/jobs/active` - Get active jobs
- `GET /api/jobs/internships` - Get internships
- `POST /api/jobs` - Create job posting
- `GET /api/jobs/{id}` - Get job details

### Applications
- `POST /api/applications` - Submit application
- `GET /api/applications/applicant/{id}` - Get user applications
- `PUT /api/applications/{id}/status` - Update application status

### Mentorship
- `GET /api/users/mentors` - Get all mentors
- `POST /api/mentorships` - Create mentorship request
- `GET /api/mentorships/mentor/{id}` - Get mentor's sessions

### Courses
- `GET /api/courses` - Get all courses
- `GET /api/courses/free` - Get free courses
- `POST /api/courses/{id}/enroll` - Enroll in course

## Key Features Implementation

### 1. Job Matching Algorithm
- Skills-based matching
- Location filtering
- Experience level matching
- Remote work options

### 2. Portfolio System
- Project showcase
- Skills display
- Experience timeline
- Downloadable resume

### 3. Mentorship Platform
- Mentor profiles with ratings
- Session scheduling
- Video call integration
- Progress tracking

### 4. Learning Platform
- Free and paid courses
- Progress tracking
- Certificates
- Skill assessments

## Security Features

- Password encryption with salt
- JWT token authentication (to be implemented)
- Input validation
- SQL injection prevention
- CORS configuration

## Future Enhancements

- **Real-time Chat**: For mentorship and job communication
- **Video Interviews**: Integrated video calling
- **AI Matching**: Machine learning for better job matching
- **Payment Integration**: For paid courses and mentorship
- **Push Notifications**: For application updates
- **Analytics Dashboard**: For employers and job seekers

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test thoroughly
5. Submit a pull request

## License

This project is licensed under the MIT License.

## Support

For support and questions, please open an issue in the repository.

---

**Nexora** - Connecting talent with opportunities through technology and mentorship. 