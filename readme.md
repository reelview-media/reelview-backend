# ReelView Backend

A microservices-based backend application for ReelView, featuring a robust authentication service with multiple authentication providers including Google OAuth2 and SMS-based OTP verification.

## 🏗️ Architecture

This project follows a microservices architecture with the following structure:

```
reelview-backend/
├── auth-service/          # Authentication microservice
│   ├── src/main/java/
│   │   └── com/reelviewmedia/authservice/
│   │       ├── controller/     # REST API endpoints
│   │       ├── service/        # Business logic
│   │       ├── model/          # JPA entities
│   │       ├── repository/     # Data access layer
│   │       ├── dto/            # Data transfer objects
│   │       ├── config/         # Configuration classes
│   │       ├── handler/        # OAuth2 success handlers
│   │       └── util/           # Utility classes
│   └── src/main/resources/
│       └── application.yaml    # Service configuration
├── build.gradle              # Root build configuration
└── settings.gradle           # Project settings
```

## 🚀 Features

### Authentication Service
- **Google OAuth2 Integration**: Seamless login with Google accounts
- **SMS OTP Verification**: Phone number-based authentication using Twilio
- **JWT Token Management**: Secure access and refresh token handling
- **Multi-Provider Support**: Unified authentication across different providers
- **User Profile Management**: Centralized user profile and identity management

### Security Features
- JWT-based authentication with configurable expiration
- Refresh token mechanism for secure token renewal
- OAuth2 client configuration for Google integration
- Spring Security integration with custom success handlers

## 🛠️ Technology Stack

- **Framework**: Spring Boot 3.1.2
- **Database**: PostgreSQL
- **Security**: Spring Security with OAuth2
- **Authentication**: JWT (JSON Web Tokens)
- **SMS Service**: Twilio Verify API
- **Build Tool**: Gradle
- **Java Version**: 17+

## 📋 Prerequisites

Before running the application, ensure you have:

- Java 17 or higher
- PostgreSQL database
- Twilio account (for SMS OTP)
- Google Cloud Console project (for OAuth2)

## ⚙️ Configuration

### Database Setup
1. Create a PostgreSQL database named `auth_db`
2. Create a user `auth_user` with password `Qmzp1?-0`
3. Update the database configuration in `auth-service/src/main/resources/application.yaml` if needed

### Twilio Configuration
1. Sign up for a Twilio account
2. Get your Account SID, Auth Token, and Verify Service SID
3. Update the Twilio configuration in `application.yaml`:
   ```yaml
   twilio:
     account_sid: YOUR_ACCOUNT_SID
     auth_token: YOUR_AUTH_TOKEN
     verify_service_sid: YOUR_VERIFY_SERVICE_SID
   ```

### Google OAuth2 Configuration
1. Create a project in Google Cloud Console
2. Enable Google+ API
3. Create OAuth2 credentials
4. Update the OAuth2 configuration in `application.yaml`:
   ```yaml
   spring:
     security:
       oauth2:
         client:
           registration:
             google:
               client-id: YOUR_CLIENT_ID
               client-secret: YOUR_CLIENT_SECRET
   ```

## 🚀 Getting Started

### 1. Clone the Repository
```bash
git clone <repository-url>
cd reelview-backend
```

### 2. Build the Project
```bash
./gradlew build
```

### 3. Run the Application
```bash
./gradlew :auth-service:bootRun
```

The authentication service will start on port 8080.

## 📡 API Endpoints

### Authentication Service (`/api/v1/auth`)

#### OTP Authentication
- **POST** `/otp/request` - Request OTP for phone number
  ```json
  {
    "phoneNumber": "+1234567890"
  }
  ```

- **POST** `/otp/verify` - Verify OTP and get tokens
  ```json
  {
    "phoneNumber": "+1234567890",
    "otpCode": "123456"
  }
  ```

#### Token Management
- **POST** `/refresh` - Refresh access token
  ```json
  {
    "refreshToken": "your_refresh_token"
  }
  ```

#### OAuth2 Authentication
- **GET** `/oauth2/authorization/google` - Initiate Google OAuth2 flow
- **GET** `/login/oauth2/code/google` - OAuth2 callback (handled automatically)

### Response Format
All authentication endpoints return:
```json
{
  "accessToken": "jwt_access_token",
  "refreshToken": "jwt_refresh_token",
  "message": "Success message"
}
```

## 🗄️ Database Schema

### UserProfile
- `id` (Primary Key)
- `name` - User's display name
- `profileImageUrl` - Profile picture URL
- `createdAt` - Account creation timestamp
- `updatedAt` - Last update timestamp

### UserIdentity
- `id` (Primary Key)
- `providerType` - Authentication provider (GOOGLE, OTP)
- `providerUserId` - Provider-specific user ID
- `email` - User's email address
- `phoneNumber` - User's phone number
- `profile` - Reference to UserProfile
- `createdAt` - Identity creation timestamp
- `lastLoginAt` - Last login timestamp
- `isActive` - Account status

### RefreshToken
- `id` (Primary Key)
- `token` - Refresh token value
- `userId` - Associated user ID
- `expiryDate` - Token expiration date

## 🔧 Development

### Project Structure
- **Controllers**: Handle HTTP requests and responses
- **Services**: Implement business logic
- **Repositories**: Data access layer using Spring Data JPA
- **Models**: JPA entities representing database tables
- **DTOs**: Data transfer objects for API communication
- **Config**: Spring configuration classes
- **Handlers**: Custom OAuth2 success handlers

### Adding New Authentication Providers
1. Add new provider type to `ProviderType` enum
2. Update `OAuth2SuccessHandler` or create new handler
3. Configure provider in `application.yaml`
4. Update `AuthService` implementation

## 🧪 Testing

Run tests using:
```bash
./gradlew test
```

## 📦 Deployment

### Docker (Recommended)
```bash
# Build Docker image
docker build -t reelview-auth-service .

# Run container
docker run -p 8080:8080 reelview-auth-service
```

### Traditional Deployment
1. Build the application: `./gradlew build`
2. Run the JAR: `java -jar auth-service/build/libs/auth-service-0.0.1-SNAPSHOT.jar`

## 🔒 Security Considerations

- JWT secrets should be stored securely (consider using environment variables)
- Database credentials should be externalized
- OAuth2 client secrets should be kept confidential
- Implement rate limiting for OTP requests
- Use HTTPS in production
- Regularly rotate JWT secrets

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Submit a pull request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 🆘 Support

For support and questions:
- Create an issue in the repository
- Contact the development team

## 🔄 Version History

- **v0.0.1-SNAPSHOT**: Initial release with Google OAuth2 and SMS OTP authentication
