# rsf-random-string-factory :speech_balloon:

> Small application to generate random unique strings.

## Description

Create a mini appliation in Spring Boot. Application needs to generate random unique strings. Users should be able to define how long the string will be - min and max length, specify possible chars of string (from what characters string should be made) and how much string he wants.

## Details

- Generate random, unique strings set with characters provided by user
- The minimal and maximal string length should be provided by the user
- The recipient of the file will be identified by the digital identifier received after the application accepts the request

## Features :sparkler:

1. The application is to be available to every user without requiring authorization.
2. Application has to have three endpoints:
    - endpoint to accept request from user (POST)
    - endpoint to return information about the current operations on server (?!)(GET)*[work in progress...]*
    - endpoint to return the set of strings
3. App needs to check how many combinations of strings can make from provided chars and if the user wants more then app returns a detailed error message. So if a user wants to get 1000 strings from chars ["a","b","c"] app should return an error message.
4. App will be available on github as a public repository. After downloading the repository there will be only **one command to run** an application and **second to run tests**. *[work in progress...]*

## API Endpoints :avocado:

| HTTP | Endpoint                           | Action                                                                        |
| :--: | :--------------------------------- | :---------------------------------------------------------------------------- |
| POST | /api/generate-strings/             | Accepts a request to generate a set of strings                                |
| GET  | /api/currently-running-operations/ | Returns information about how many operations are currently running on server |
| GET  | /api/return-generated-strings/:id/ | Returns generate a list of strings based on the supplied code                 |

## API Instruction

1. Request body

```json
{
  "characters": "abcd",
  "min": "2",
  "max": "3",
  "combinations": 4
}
```

## Technologies and Tools :wrench:

[![Technologies](https://skillicons.dev/icons?i=java,spring,redis,hibernate,vscode&theme=light)](https://skillicons.dev)

## Project structure :world_map: :file_folder:

```markdown
. 
├── src/ - to update
│   ├── main/
│   │   ├── java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java
├── .gitattributes
├── .gitignore
├── mvnw
├── mvnw.cmd
└── pom.xml
```
