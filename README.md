# Event Calendar

A command-line application in Java to schedule events between several users, preventing time conflicts. Built as a university programming project.

## Features
- Register users
- Schedule events with several participants, checking everyone's availability
- Cancel events (only by the user who proposed them)
- Show a user's events in chronological order
- Show the events with the most participants
- Load initial users and events from a file

## Technologies and concepts
Java, object-oriented programming, arrays that grow dynamically, custom iterator, selection sort, file reading.

## How to run
Requires JDK 17 or later. From the project root:

```bash
javac -d out *.java
java -cp out Main
```

The first line you type must be the path to the initial data file. Format: number of users, one name per line, number of events, then each event. For example:

```
2
ana
rui
1
study 1 10 12
2
ana rui
```

## Commands

| Command | Format |
|---|---|
| Create user | `create <name>` |
| Schedule event | `schedule <event> <day> <start> <end>`, next line: number of participants, next line: names (proposer first) |
| Cancel event | `cancel <event> <user>` |
| Show a user's events | `show <user>` |
| Top events | `top` |
| Exit | `exit` |

User and event names cannot contain spaces.

## Authors
Miguel Aleixo Fernandes and Francisco Sobral
