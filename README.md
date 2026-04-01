# Xlack API

A real-time messaging API built with Spring Boot, designed for Slack-like functionality including channels, direct messages, reactions, and user mentions.

## 🚀 Features

- **Channel Messaging**: Send messages to public channels with threading support
- **Direct Messaging**: Private conversations between users
- **Reactions**: Add emoji reactions to messages
- **User Mentions**: Automatic mention detection and notifications
- **RESTful API**: Clean, documented endpoints
- **Global Logging**: Automatic request/response logging
- **Exception Handling**: Centralized error management
- **DTO Pattern**: Secure entity encapsulation

## 🏗 Architecture

### Layers
- **Controller Layer**: HTTP request handling with DTOs
- **Service Layer**: Business logic and entity-DTO mapping
- **Repository Layer**: JPA data access
- **DTO Layer**: Data transfer objects for API responses

### Key Components
- `ChannelMessageService`: Handles channel message operations
- `DirectMessageService`: Manages direct messages
- `ReactionService`: Processes message reactions
- `UserMentionService`: Extracts and processes mentions
- `DTOMapperService`: Maps entities to DTOs
- `GlobalExceptionHandler`: Centralized exception handling
- `LoggingInterceptor`: Global request/response logging

## 📋 API Endpoints

### Messages
- `POST /api/v1/messages/channel` - Send message to channel
- `POST /api/v1/messages/direct` - Send direct message
- `POST /api/v1/messages/reactions` - Add reaction to message

### Management
- `GET /manage/channels` - List all channels
- `GET /manage/users` - List all users

## 🛠 Technologies

- **Java 11+**
- **Spring Boot 2.7+**
- **Spring Data JPA**
- **H2 Database** (for development)
- **Lombok** (for boilerplate reduction)
- **JUnit 5** (for testing)
- **Mockito** (for mocking)

## 🚀 Getting Started

### Prerequisites
- Java 11 or higher
- Maven 3.6+

### Installation

1. Clone the repository:
```bash
git clone <repository-url>
cd xlack_api
```

2. Build the project:
```bash
mvn clean compile
```

3. Run the application:
```bash
mvn spring-boot:run
```

The API will be available at `http://localhost:8080`

### Testing

Run unit tests:
```bash
mvn test
```

Run with coverage:
```bash
mvn test jacoco:report
```

## 📁 Project Structure

```
src/
├── main/
│   ├── java/com/xlack/
│   │   ├── controller/
│   │   │   ├── GlobalExceptionHandler.java
│   │   │   ├── LoggingInterceptor.java
│   │   │   ├── ManageController.java
│   │   │   ├── MessageController.java
│   │   │   └── WebConfig.java
│   │   ├── publisher/
│   │   │   └── MessagePublisher.java
│   │   ├── service/
│   │   │   ├── ChannelMessageService.java
│   │   │   ├── DirectMessageService.java
│   │   │   ├── DTOMapperService.java
│   │   │   ├── ReactionService.java
│   │   │   ├── UserMentionService.java
│   │   │   ├── dto/
│   │   │   │   ├── ChannelDTO.java
│   │   │   │   ├── MessageDTO.java
│   │   │   │   ├── SendMessageRequestDTO.java
│   │   │   │   └── UserDTO.java
│   │   │   ├── exception/
│   │   │   │   ├── ResourceNotFoundException.java
│   │   │   │   └── UserNotInChannelException.java
│   │   │   ├── impl/
│   │   │   │   ├── ChannelMessageServiceImpl.java
│   │   │   │   ├── ChannelServiceImpl.java
│   │   │   │   ├── DirectMessageServiceImpl.java
│   │   │   │   ├── ReactionServiceImpl.java
│   │   │   │   └── UserMentionServiceImpl.java
│   │   │   └── repository/
│   │   │       ├── model/
│   │   │       │   ├── Channel.java
│   │   │       │   ├── Message.java
│   │   │       │   ├── Notification.java
│   │   │       │   ├── Reaction.java
│   │   │       │   └── User.java
│   │   │       └── ChannelMemberRespository.java
│   │   │       └── MessageRepository.java
│   │   │       └── NotificationRepository.java
│   │   │       └── ReactionRespository.java
│   │   │       └── UserRepository.java
│   │   └── XlackApplication.java
│   └── resources/
│       ├── application.yml
│       └── client.html
└── test/
    └── java/com/xlack/service/impl/
        ├── ChannelMessageServiceImplTest.java
        ├── ChannelServiceImplTest.java
        ├── DirectMessageServiceImplTest.java
        ├── ReactionServiceImplTest.java
        └── UserMentionServiceImplTest.java
```

## 🔧 Configuration

### Application Properties
Located in `src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:h2:mem:testdb
    driver-class-name: org.h2.Driver
  jpa:
    hibernate:
      ddl-auto: create-drop
    show-sql: true
```

## 🧪 Testing Strategy

- **Unit Tests**: Service layer testing with Mockito
- **Integration Tests**: Full application context testing
- **Coverage**: Aim for 80%+ code coverage

### Test Structure
- Tests mirror implementation classes
- Mock external dependencies (repositories, publishers)
- Test happy paths and error scenarios
- Validate exception handling

## 📚 API Documentation

### Send Channel Message
```http
POST /api/v1/messages/channel
Content-Type: application/json

{
  "content": "Hello @user!",
  "senderId": 1,
  "channelId": "general",
  "parentId": null
}
```

### Send Direct Message
```http
POST /api/v1/messages/direct
Content-Type: application/json

{
  "senderId": "1",
  "receiverId": "user2",
  "content": "Private message"
}
```

### Add Reaction
```http
POST /api/v1/messages/reactions
Content-Type: application/json

{
  "messageId": "msg-123",
  "userId": "user1",
  "type": "thumbs_up"
}
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests
5. Submit a pull request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 📞 Support

For questions or issues, please open a GitHub issue.