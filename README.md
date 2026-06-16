# Number Classification Testing

A Java project focused on testing a simple number classification function using different JUnit 4 testing techniques.

## Overview

The project classifies integer values into four categories:

- `Negative` for numbers below 0
- `Zero` for 0
- `Small` for numbers from 1 to 10
- `Large` for numbers greater than 10

The main purpose of the project is to demonstrate test design, boundary testing, parameterized testing, input-space coverage, and theory-based testing.

## Features

- Classifies integers into clear output categories
- Covers negative, zero, small, and large inputs
- Includes boundary-value tests
- Includes parameterized tests
- Includes input-space tests
- Includes path-based tests
- Includes theory-based tests

## Tech Stack

- Java
- JUnit 4
- Eclipse Java project structure

## Project Structure

```text
NumberClassification/
├── src/
│   ├── NumberClassifier.java
│   ├── InputSpaceTest.java
│   ├── ParameterizedTest.java
│   ├── TestPathsTest.java
│   └── TheoriesTest.java
└── testing/
```

## Classification Logic

```java
public static String classify(int n) {
    if (n < 0) return "Negative";
    if (n == 0) return "Zero";
    if (n <= 10) return "Small";
    return "Large";
}
```

## Test Coverage

The tests cover:

- Typical negative values
- Minimum integer boundary
- Zero
- Lower and upper boundaries for the small range
- First large value after the small range
- Typical large values
- Maximum integer boundary
- Non-null output
- Valid category output

## How To Run

1. Open the project in Eclipse.
2. Make sure JUnit 4 is available in the project build path.
3. Run the test classes from the `src` folder:

```text
InputSpaceTest
ParameterizedTest
TestPathsTest
TheoriesTest
```

## Concepts Demonstrated

- Unit testing
- Boundary-value analysis
- Input-space partitioning
- Parameterized testing
- Theory-based testing
- Path-based test design
