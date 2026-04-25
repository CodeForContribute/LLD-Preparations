# Design a Logging Framework

## Interviewer Prompt

> "Design a logging framework like Log4j or SLF4J. The logger should support multiple log levels (DEBUG, INFO, WARN, ERROR, FATAL). Log messages should be sent to different destinations - console, file, database, etc. Each handler should only process messages at or above its configured level. How would you design this?"

## Requirements to Clarify

1. **Log levels**: DEBUG, INFO, WARN, ERROR, FATAL - with priority ordering?
2. **Multiple handlers**: Same message to console AND file?
3. **Filtering**: Each handler filters by minimum log level?
4. **Format**: Timestamp, level, message, class name?
5. **Performance**: Logging shouldn't slow down the application
6. **Thread safety**: Multiple threads logging simultaneously?
7. **Global access**: Single logger instance across the app?

## Key Design Decisions

- How do you **chain handlers** so a message flows through all of them? (Chain of Responsibility)
- How do you ensure **single logger instance**? (Singleton)
- How does each handler **filter by level**?
- How do you make adding new handlers **easy**? (Open/Closed Principle)

## Patterns to Consider

- **Chain of Responsibility** - log handlers chained together
- **Singleton** - global logger instance
- **Observer** - handlers as observers of log events

## Difficulty: Medium | Companies: Amazon, Uber, Microsoft

---
*Try to design the classes, relationships, and key methods before looking at the solution code.*
