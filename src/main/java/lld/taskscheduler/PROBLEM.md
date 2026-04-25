# Design a Task Scheduler

## Interviewer Prompt

> "Design a task scheduler. Tasks have a priority and an execution time. The scheduler should always execute the highest priority task first. If two tasks have the same priority, execute the one that was scheduled earlier. Tasks can be added dynamically while the scheduler is running. How would you design this?"

## Requirements to Clarify

1. **Priority**: Numeric? Enum (HIGH, MEDIUM, LOW)?
2. **Execution**: Immediate or scheduled for a future time?
3. **Recurring**: One-time or recurring tasks?
4. **Dependencies**: Can a task depend on another task completing first?
5. **Concurrency**: Single-threaded or thread pool?
6. **Cancellation**: Can tasks be cancelled before execution?
7. **Error handling**: What if a task fails? Retry?

## Key Design Decisions

- What data structure gives you **highest priority first**? (PriorityQueue / Min-Heap)
- How do you break **priority ties** by submission time? (Comparable with two fields)
- How do you handle **dynamic task addition** while scheduler runs?
- How do you model **task states**? (Pending, Running, Completed, Failed)

## Patterns to Consider

- **Strategy** - different scheduling algorithms
- **Observer** - notify when task completes/fails

## Difficulty: Medium | Companies: Microsoft, Amazon, Google

---
*Try to design the classes, relationships, and key methods before looking at the solution code.*
