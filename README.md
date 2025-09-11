# SmartBear_take_home
Andela Smart Bear take home Assignment

# Spoken Time API

A Spring Boot application that converts time into spoken word representations in multiple languages.

## Description

This service provides REST endpoints to:
- Convert time to spoken words in different languages
- Get all available hour/minute translations
- Support multiple language translations

## System Requirements

- Java 17+
- Maven 3.8+
- Spring Boot 3.x

## Building the Application

1. Clone the repository:

2. Build the application: mvn clean install

3. Start the Application: mvn spring-boot:run


The application will start on `http://localhost:8090`

## API Endpoints

### Health Check
- GET `/api/time/ping`
    - Returns a simple message to verify service is running

### Minutes Endpoints
- GET `/api/time/minutes/{languageCode}`
    - Returns all minute translations for specified language
- GET `/api/time/minutes/{languageCode}/enriched`
    - Returns detailed minute translations including metadata

### Hours Endpoints
- GET `/api/time/hours/{languageCode}`
    - Returns all hour translations for specified language
- GET `/api/time/hours/{languageCode}/enriched`
    - Returns detailed hour translations including metadata

### Time Translation Endpoints
- GET `/api/time/translate/{languageCode}?time=HH:mm`
    - Translates time from HH:mm format to words
- GET `/api/time/translate/{languageCode}/{hour}/{minute}`
    - Translates time from separate hour and minute values to words

## Testing the Endpoints

You can test the endpoints using curl commands:

```bash
# Health check
curl http://localhost:8090/api/time/ping

# Get all minutes in English
curl http://localhost:8090/api/time/minutes/en

# Get all hours in English
curl http://localhost:8090/api/time/hours/en

# Translate specific time (e.g., 3:30)
curl http://localhost:8090/api/time/translate/en/3/30

# Translate time using time parameter
curl "http://localhost:8090/api/time/translate/en?time=15:45"
```




