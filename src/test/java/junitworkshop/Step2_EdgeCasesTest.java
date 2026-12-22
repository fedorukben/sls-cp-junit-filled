// ============================================================
// Ontario Tech University | Student Learning Support (SLS)
// Teaching and Learning Centre · Coding and Programming
// ------------------------------------------------------------
// File:        Step2_EdgeCasesTest.java
// Topic:       Testing with JUnit
// Course:      CSCI 2020U
// Description: Choosing test cases for letterGrade(): typical values,
//              boundaries, and the values just below them. The
//              exactly-80 test catches the bug in the starter code.
// Author:      Benjamin D. Fedoruk
// Contact:     Benjamin.Fedoruk@ontariotechu.ca
// Created:     2026-12-22
// License:     SPDX-License-Identifier: MIT  (see LICENSE)
//
// This is a learning resource, not an assignment solution.
// Do not submit it, or adapt it and submit it, as your own work.
// ============================================================

package junitworkshop;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

// Run just this step with:
//
//     mvn test -Dtest=Step2_EdgeCasesTest
//
// The hard part of testing isn't JUnit. It's deciding WHICH inputs
// to try. One passing test proves almost nothing: the code might only
// work for that one value.
//
// letterGrade() uses this scale:
//
//   80 and up: A     70 to under 80: B     60 to under 70: C
//   50 to under 60: D     under 50: F
//
// Where would YOU most likely make a mistake writing this? Not at 85
// or 42. At the edges between letters: is exactly 80 an A or a B?
// Bugs cluster at boundaries, so that's where tests go:
//
//   1. A typical value in the middle of a range
//   2. The boundary value itself (exactly 80)
//   3. The value just below it (79.9)
//   4. The very top and bottom of the whole scale (100 and 0)

class Step2_EdgeCasesTest {

    // 1. Typical values: easy, and they should obviously work.
    @Test
    void eightyFiveIsAnA() {
        GradeCalculator calc = new GradeCalculator();
        assertEquals("A", calc.letterGrade(85));
    }

    @Test
    void fortyTwoIsAnF() {
        GradeCalculator calc = new GradeCalculator();
        assertEquals("F", calc.letterGrade(42));
    }

    // 2. THE BUG HUNT. In the starter code, this test FAILS:
    //
    //     expected: <A> but was: <B>
    //
    // A student with exactly 80% is being given a B. Open
    // GradeCalculator.letterGrade and compare the A line with the
    // lines below it. One character is different. Fix it, then run
    // the whole class again: every test should pass, including the
    // ones that were already passing. (That second part is why you
    // keep old tests around.)
    //
    // Notice that the two typical-value tests above passed even with
    // the bug. Only a boundary test could find it.
    @Test
    void exactlyEightyIsAnA() {
        GradeCalculator calc = new GradeCalculator();
        assertEquals("A", calc.letterGrade(80));
    }

    // 3. Just below the boundary.
    @Test
    void justUnderEightyIsAB() {
        GradeCalculator calc = new GradeCalculator();
        assertEquals("B", calc.letterGrade(79.9));
    }

    // The same pair at the pass/fail line, where a mistake hurts most.
    @Test
    void exactlyFiftyIsAD() {
        GradeCalculator calc = new GradeCalculator();
        assertEquals("D", calc.letterGrade(50));
    }

    @Test
    void justUnderFiftyIsAnF() {
        GradeCalculator calc = new GradeCalculator();
        assertEquals("F", calc.letterGrade(49.9));
    }

    // 4. The ends of the whole scale.
    @Test
    void oneHundredIsAnA() {
        GradeCalculator calc = new GradeCalculator();
        assertEquals("A", calc.letterGrade(100));
    }

    @Test
    void zeroIsAnF() {
        GradeCalculator calc = new GradeCalculator();
        assertEquals("F", calc.letterGrade(0));
    }

    // Notice the repetition: "new GradeCalculator()" in every test,
    // and eight tests that differ only in two values. Step 3 fixes
    // both.
}
