// ============================================================
// Ontario Tech University | Student Learning Support (SLS)
// Teaching and Learning Centre · Coding and Programming
// ------------------------------------------------------------
// File:        Step1_FirstTest.java
// Topic:       Testing with JUnit
// Course:      CSCI 2020U
// Description: First tests for average(): the arrange-act-assert
//              shape, assertEquals (with a tolerance for doubles),
//              and how to read a failing test.
// Author:      Benjamin D. Fedoruk
// Contact:     Benjamin.Fedoruk@ontariotechu.ca
// Created:     2026-12-22
// License:     SPDX-License-Identifier: MIT  (see LICENSE)
//
// This is a learning resource, not an assignment solution.
// Do not submit it, or adapt it and submit it, as your own work.
// ============================================================

package junitworkshop;

// "import static" lets us write assertEquals(...) instead of
// Assertions.assertEquals(...) every time.
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

// Run just this step with:
//
//     mvn test -Dtest=Step1_FirstTest
//
// (In IntelliJ or VS Code, the green arrow next to the class name
// does the same thing.)
//
// WHAT JUNIT IS
//   JUnit is the standard tool for writing automated tests in Java.
//   Instead of running your program and eyeballing the output, you
//   write small methods that check the answers for you, and you can
//   re-run all of them in seconds every time you change something.
//
// WHERE TESTS LIVE
//   The code being tested is in src/main/java.
//   The tests are in src/test/java, in the SAME package.
//   Maven keeps them apart so tests never end up in the real program.
//
// WHAT A TEST IS
//   A test is a method marked @Test. JUnit finds every one, runs it,
//   and reports PASS if it finishes, or FAIL if an assertion inside it
//   turns out to be false. You never call test methods yourself.

class Step1_FirstTest {

    // Every test has the same three parts:
    //
    //   ARRANGE: set up what you need (an object, some input).
    //   ACT:     call the ONE method you're testing.
    //   ASSERT:  check the result against what it should be.
    //
    // The method name says what should be true. When a test fails,
    // the name is the first thing you read, so make it a sentence.
    @Test
    void averageOfThreeEqualMarksIsThatMark() {
        // Arrange
        GradeCalculator calc = new GradeCalculator();
        int[] marks = {75, 75, 75};

        // Act
        double result = calc.average(marks);

        // Assert: assertEquals(EXPECTED, ACTUAL, TOLERANCE).
        // Expected goes FIRST. The failure message reads
        // "expected: <75.0> but was: <...>", so swapping them makes
        // the message lie to you.
        assertEquals(75.0, result, 0.001);
    }

    // WHY THE THIRD NUMBER?
    //   average() returns a double, and doubles are stored in binary,
    //   so most decimals are slightly off: 0.1 + 0.2 is actually
    //   0.30000000000000004. Comparing doubles for exact equality
    //   fails for silly reasons. The tolerance (also called "delta")
    //   says "close enough counts": here, within 0.001.
    //
    //   Use a tolerance for double and float. Never for int or String.
    @Test
    void averageCanBeAFraction() {
        GradeCalculator calc = new GradeCalculator();
        int[] marks = {70, 85, 90};

        // Worked out BY HAND: 245 / 3 = 81.666...
        // Never run the code and copy what it prints as the expected
        // answer. That just makes the test agree with whatever the code
        // already does, bugs included.
        assertEquals(81.667, calc.average(marks), 0.001);
    }

    // A good habit from the start: test the small and extreme cases.
    // One mark, and the lowest possible marks.
    @Test
    void averageOfOneMarkIsThatMark() {
        GradeCalculator calc = new GradeCalculator();
        assertEquals(64.0, calc.average(new int[] {64}), 0.001);
    }

    @Test
    void averageOfAllZerosIsZero() {
        GradeCalculator calc = new GradeCalculator();
        assertEquals(0.0, calc.average(new int[] {0, 0, 0, 0}), 0.001);
    }

    // TRY IT: make a test fail on purpose.
    //
    //   Change 81.667 to 82.0 and run again. Read the whole failure
    //   report: the test's name, "expected: <82.0> but was:
    //   <81.66666666666667>", and the line number. That's everything
    //   you need to track down a real bug. Then change it back.
    //
    //   A test you've never seen fail is a test you can't trust.
}
