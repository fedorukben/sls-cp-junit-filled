# Testing with JUnit

A 60-minute live coding workshop from Ontario Tech's **Student Learning Support** (Coding and Programming), made for **CSCI 2020U**. You don't need to have seen JUnit, or done any testing, before.

You'll test a small `GradeCalculator` class that works out averages and letter grades. By the end you'll have written about 30 tests, used them to find a real bug, and written a method "test-first".

**This is the completed version**, with every test written and the code fixed, for checking your work after the session. The version to work through is the starter: [sls-cp-junit-starter](https://github.com/fedorukben/sls-cp-junit-starter). Run `mvn test` here and all 33 tests pass.

## What you need

Install these before the session. It saves a lot of time on the day.

1. **A JDK, version 17 or newer.** Check with `java -version` and `javac -version`. If you don't have one, install [Eclipse Temurin](https://adoptium.net/).
2. **Maven**, the build tool that downloads JUnit and runs the tests. Check with `mvn -version`. Install it from [maven.apache.org](https://maven.apache.org/install.html), or with `brew install maven` on a Mac. (IntelliJ IDEA comes with Maven built in, so if you use IntelliJ you can skip this and run tests from the IDE.)
3. **An IDE.** IntelliJ IDEA (Community Edition is free) is recommended. VS Code works too with the *Extension Pack for Java*.

### Check that it works

Download or clone the repo, open a terminal in the folder that has `pom.xml` in it, and run:

```
mvn test -Dtest=SetupCheckTest
```

The first run downloads JUnit, so it takes a minute. You're ready when you see:

```
Tests run: 1, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

In IntelliJ: **File → Open**, choose the folder with `pom.xml`, wait for it to finish loading, then open `src/test/java/junitworkshop/SetupCheckTest.java` and click the green arrow beside the class name.

## How the project is laid out

```
src/
  main/java/junitworkshop/
    GradeCalculator.java        <- the code being tested
  test/java/junitworkshop/
    SetupCheckTest.java         <- run this before the session
    Step1_FirstTest.java        <- your first tests
    Step2_EdgeCasesTest.java    <- choosing good test cases (and a bug hunt)
    Step3_SetupAndErrorsTest.java
    Step4_TestFirstTest.java    <- test-driven development
pom.xml                         <- tells Maven to use JUnit 5
```

The code being tested lives in `src/main/java`. The tests live in `src/test/java`, in the same package. Maven keeps them apart so tests never end up inside the real program.

Every file is heavily commented. Read the comments as you go: they explain what each part does and why.

## The four steps

| Step | File | What you'll learn |
|---|---|---|
| 1 | `Step1_FirstTest.java` | What a test is. The arrange-act-assert pattern. `assertEquals`, and why comparing `double`s needs a tolerance. How to read a failing test. |
| 2 | `Step2_EdgeCasesTest.java` | Choosing test cases: typical values, boundaries, and values just below them. One of these tests finds a bug in `GradeCalculator`, and you fix it. |
| 3 | `Step3_SetupAndErrorsTest.java` | `@BeforeEach` for shared setup, `@ParameterizedTest` to run one test over a table of inputs, and `assertThrows` to check that bad input is rejected. |
| 4 | `Step4_TestFirstTest.java` | Test-driven development: write the tests for `averageDroppingLowest()` first, watch them fail, then write the method. |

## Running tests

| To run... | In a terminal | In IntelliJ |
|---|---|---|
| one step | `mvn test -Dtest=Step1_FirstTest` | green arrow beside the class name |
| one test | `mvn test -Dtest=Step1_FirstTest#averageCanBeAFraction` | green arrow beside the method |
| everything | `mvn test` | right-click `src/test/java` → **Run 'All Tests'** |

## Session plan (60 minutes)

| Time | Segment | Notes |
|---|---|---|
| 0:00–0:05 | Why test? | Running your program and eyeballing the output doesn't scale. Tests re-check everything in seconds, every time you change something. |
| 0:05–0:17 | **Step 1:** First tests | Write the first test together, saying "arrange, act, assert" out loud. Then make a test fail on purpose and read the report line by line. Explain the `double` tolerance. |
| 0:17–0:32 | **Step 2:** Choosing test cases | Ask the room where a letter-grade method is most likely to be wrong *before* writing any tests. The exactly-80 test fails: let students find the one-character bug and fix it. Point out that the typical-value tests passed with the bug in place. |
| 0:32–0:45 | **Step 3:** Setup and errors | Turn Step 2's eight near-copies into one parameterized test. Stress the lambda in `assertThrows`: why the code is handed over, not called. |
| 0:45–0:57 | **Step 4:** Test first | Write the tests, run them (red), write the method (green), run the whole suite. Ask which test passes before the method exists, and why. |
| 0:57–1:00 | Wrap-up | Tests are only as good as the cases you choose. Mention 1:1s and Coding and Programming Study Hall. |

**If you're short on time:** Part C of Step 3 (`assertThrows`) can be shown rather than typed. Keep the Step 2 bug hunt: it's the moment the whole idea clicks.

**If you're ahead:** add rows to the parameterized table in Step 3 (try `79.99` and `80.01`), or write tests for a new rule of your own, such as an `"A+"` grade for 90 and up, before changing the code.

## Common errors

**`mvn: command not found`**
Maven isn't installed, or isn't on your PATH. Either install it (see above) or run the tests from IntelliJ, which has Maven built in.

**`release version 17 not supported`** or **`invalid target release`**
Your JDK is older than 17. Check `java -version` and install a newer JDK.

**`Tests run: 0` or "No tests were executed"**
The test class name must end in `Test`, the class and methods need the `@Test` annotation from `org.junit.jupiter.api`, and the file must be under `src/test/java`. Also check you're in the folder with `pom.xml`.

**`cannot find symbol: method assertEquals`**
The `import static org.junit.jupiter.api.Assertions.assertEquals;` line is missing. Each assertion you use needs its own import (or use `Assertions.*`).

**A test of a `double` fails with "expected: <81.67> but was: <81.66666666666667>"**
You need the third argument: `assertEquals(81.667, actual, 0.001)`. Doubles are almost never exactly equal.

**`expected: <B> but was: <A>`** (the values look swapped)
The expected value goes **first**: `assertEquals(expected, actual)`. Swapping them doesn't change whether the test passes, but it makes the failure message misleading.

**`assertThrows` fails with "Expected IllegalArgumentException to be thrown, but nothing was thrown"**
The code didn't throw. Check the input really is invalid, and that the call is inside the lambda: `() -> calc.average(...)`.

**IntelliJ shows red imports for `org.junit`**
The Maven project hasn't finished loading. Wait for the progress bar, or open the Maven panel and click **Reload All Maven Projects**.

## Getting help

Book a 1:1 with a Coding and Programming Subject Specialist through QuadC, or drop in to Coding and Programming Study Hall.

## License

Code is released under the MIT License (see `LICENSE`). This is a learning resource, not an assignment solution. Don't submit it, or adapt it and submit it, as your own work.
