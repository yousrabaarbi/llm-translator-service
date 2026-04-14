# LLM Translator Service

## Project Description
This project is an LLM-powered RESTful web service that translates text into Moroccan Darija.  
It is built using Jakarta RESTful Web Services, Maven, Tomcat, and Google Gemini API.

## Features
- REST endpoint for translation
- JSON request/response
- Deployable on Apache Tomcat 10
- Tested using Thunder Client
- Gemini API integration

## Endpoint
### POST `/api/translate`

### Request
```json
{
  "text": "Hello my friend"
}
