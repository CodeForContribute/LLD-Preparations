# Design an In-Memory File System

## Interviewer Prompt

> "Design an in-memory file system. It should support creating files and directories, navigating between directories, listing contents, and getting the size of a file or directory. A directory's size is the sum of all files inside it (recursively). Files and directories should be treated uniformly where possible. How would you design this?"

## Requirements to Clarify

1. **Operations**: Create file/dir, delete, move, rename, list, get size?
2. **Paths**: Absolute paths? Relative paths? Both?
3. **Size**: File has a size; directory size = sum of children?
4. **Hierarchy**: Nested directories? Max depth?
5. **Search**: Find files by name? By extension?
6. **Permissions**: Read/write/execute? Owner/group?
7. **Symbolic links**: Shortcuts/symlinks?

## Key Design Decisions

- How do you treat **files and directories uniformly**? (Composite Pattern!)
- How do you compute **directory size recursively**?
- How do you model the **tree structure**? (Directory has List<FileSystemEntry>)
- How do you **display** the tree with indentation?

## Patterns to Consider

- **Composite** - files (leaf) and directories (composite) treated uniformly
- **Iterator** - traverse the file system tree

## Difficulty: Medium | Companies: Amazon, Google, Microsoft

---
*Try to design the classes, relationships, and key methods before looking at the solution code.*
