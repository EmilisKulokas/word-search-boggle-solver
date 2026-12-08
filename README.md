# Word Search & Boggle Solver

A Java console application that implements and compares two
word-searching algorithms using dictionary-based validation,
prefix pruning, depth-first search, and backtracking.

Developed as part of Software Engineering studies at
Kaunas University of Technology (KTU).

## Overview

The application finds valid dictionary words in square letter
grids using two different search approaches.

| Word Search | Boggle Solver |
|-------------|---------------|
| Straight-line searching | Recursive searching |
| Eight search directions | Eight neighbouring cells |
| Iterative implementation | DFS and backtracking |
| Prefix pruning | Prefix pruning |

Both algorithms return unique dictionary words containing
at least four characters.

## Key Features

- Word searching in eight directions
- Recursive DFS and backtracking
- HashSet-based dictionary lookup
- Prefix-based search optimisation
- Duplicate word prevention
- Cell reuse prevention in Boggle
- Three execution modes
- Algorithm performance comparison
- Reproducible performance testing

## Algorithm Demonstration

### Word Search

Words are found horizontally, vertically, or diagonally
without changing the search direction.

```
J A V A X
B C D E F
G H I K L
M N O P Q
R S T U W
```

Example word: JAVA

Search path:

```
J -> A -> V -> A
```

### Boggle Solver

Words are constructed by moving between adjacent cells.
The search direction can change, but each cell can only
be used once within a single word.

```
C O X X
X D X X
X E X X
X X X X
```

Example word: CODE

Search path:

```
C -> O
     |
     D
     |
     E
```

The examples are illustrative and require the corresponding
words to be present in the input dictionary.

## Search Optimisation

Both algorithms use prefix pruning to avoid exploring
sequences that cannot form valid dictionary words.

For example, inserting the word "java" creates the
following prefixes:

```
j
ja
jav
java
```

If a generated sequence is not present in the prefix set,
the current search path is terminated.

The dictionary uses two HashSet collections:

- words: stores complete dictionary words
- prefixes: stores valid word prefixes

This provides efficient average-case hash-based lookup.

## Project Structure

```
word-search-boggle-solver/
├── src/
│   ├── Board.java
│   ├── Dictionary.java
│   ├── WordSearch.java
│   ├── BoggleSearch.java
│   ├── Main.java
│   └── PerformanceTest.java
├── data/
├── .gitignore
└── README.md
```

## Class Responsibilities

| Class | Responsibility |
|-------|----------------|
| Board | Stores the letter grid and validates coordinates |
| Dictionary | Stores words and prefixes using HashSet |
| WordSearch | Implements straight-line word searching |
| BoggleSearch | Implements recursive DFS and backtracking |
| Main | Handles input and execution modes |
| PerformanceTest | Measures and compares execution times |

## Execution Modes

| Mode | Description |
|------|-------------|
| word | Runs the Word Search algorithm |
| boggle | Runs the Boggle Solver |
| compare | Runs both algorithms and compares execution times |

Word Search is the default execution mode.

## Getting Started

### Requirements

- Java Development Kit (JDK)
- Git (optional)
- IntelliJ IDEA or another Java IDE (optional)

No external Java libraries are required.

### Clone the Repository

```bash
git clone https://github.com/EmilisKulokas/word-search-boggle-solver.git
cd word-search-boggle-solver
```

### Compile

Run the following command from the project root:

```bash
javac -d out src/*.java
```

### Input Format

The application reads the board and dictionary from
standard input.

The input must contain:

1. Board size N
2. N x N letters
3. Dictionary words

Example input:

```
4
j a v a
c o d e
t e s t
d a t a
java
code
test
data
```

### Run Word Search

Windows PowerShell:

```powershell
Get-Content data/input.txt | java -cp out Main word
```

### Run Boggle Solver

```powershell
Get-Content data/input.txt | java -cp out Main boggle
```

### Compare Both Algorithms

```powershell
Get-Content data/input.txt | java -cp out Main compare
```

The compare mode displays the words found, the number
of unique words, and the execution time in milliseconds.

Output order is not guaranteed because results are
stored in HashSet collections.

## Performance Testing

The PerformanceTest class compares the execution times
of both search algorithms.

Run the performance test:

```bash
java -cp out PerformanceTest
```

## Usage Examples

The following examples were executed using the
provided `data/input.txt` file.

### Word Search Output

```text
java
avaj
koda
test
abcd
```

Total unique words found: 5.

### Boggle Solver Output

```text
java
avaj
koda
test
kodas
abcd
```

Total unique words found: 6.

### Console Demonstration

![Algorithm Comparison](docs/comparison-output.png)

### Algorithm Comparison

| Metric | Word Search | Boggle |
|--------|------------:|-------:|
| Unique words found | 5 | 6 |
| Execution time (ms) | 0.5025 | 0.3955 |

The Boggle algorithm found an additional word,
`kodas`, by allowing changes in search direction.

This example demonstrates the functional difference
between straight-line searching and recursive
backtracking.

Execution times represent a single run and may vary.


### Benchmark Configuration

| Parameter | Value |
|-----------|-------|
| Board sizes | 10, 20, 50, 100, 200 |
| Dictionary size | 8 words |
| JVM warm-up iterations | 10 per board size |
| Measured repetitions | 20 per board size |
| Random seed | 123 |
| Timing method | System.nanoTime() |
| Result unit | Milliseconds |

The reported execution time is the average of
20 measured search executions.

Board generation, dictionary construction, and search
object construction are excluded from the timed section.

The benchmark is intended for educational comparison,
rather than production-grade performance measurement.

### Benchmark Results

| Board Size | Word Search (ms) | Boggle (ms) |
|------------|-----------------:|------------:|
| 10 x 10    | 0.217385         | 0.078000    |
| 20 x 20    | 0.493825         | 0.237695    |
| 50 x 50    | 0.530515         | 0.966735    |
| 100 x 100  | 1.665745         | 1.019315    |
| 200 x 200  | 5.621730         | 3.407530    |

### Performance Visualisation

![Performance Comparison](./docs/performance-results.png)

### Results Analysis

- Execution time generally increases with board size.
- Boggle achieved lower execution times in four out of
  five tested board sizes.
- Word Search performed better on the 50 x 50 board.
- On the 200 x 200 board, Boggle required approximately
  39.4% less execution time.
- Prefix pruning helps reduce unnecessary search operations.

These results represent a single benchmark run using a
small dictionary of eight words. Performance may vary
depending on dictionary size, board content, hardware,
and JVM behaviour.

The results do not establish that Boggle is universally
faster than Word Search.

## Complexity Analysis

Let:

- N be the width and height of the square board.
- L be the maximum dictionary word length.
- K = min(N, L).
- D = min(N², L).

| Algorithm | Upper bound on search operations |
|-----------|----------------------------------|
| Word Search | O(N² × 8 × K) |
| Boggle Solver | O(N² × 8^D) |

The Boggle Solver explores a significantly larger
potential search space because the search direction
can change at every step.

Prefix pruning and visited-cell tracking reduce the
number of explored paths in practice.

These bounds describe search operations. Java string
creation and hashing add additional character-processing
costs.

## Testing

The application supports testing scenarios involving:

- Words in all eight directions
- Repeated word occurrences
- Shared dictionary prefixes
- Boards without valid words
- Boggle cell reuse prevention
- Minimum word length validation

## Current Limitations

- Only square letter grids are supported.
- Dictionary matching is case-sensitive.
- Words shorter than four characters are ignored.
- Input data must follow the expected format.
- Results are not returned in alphabetical order.
- Performance measurements may vary depending on
  hardware and JVM behaviour.

## Possible Improvements

- Add automated unit tests using JUnit.
- Implement a Trie-based dictionary.
- Support rectangular boards.
- Improve input validation.
- Add a graphical user interface.
- Introduce JMH-based performance benchmarking.

## Author

**Emilis Kulokas**

Software Engineering Student  
Kaunas University of Technology

- LinkedIn: https://www.linkedin.com/in/emilis-kulokas/
- GitHub: https://github.com/EmilisKulokas

## Academic Context

This project was developed as part of university coursework
and is shared for educational and portfolio purposes.
