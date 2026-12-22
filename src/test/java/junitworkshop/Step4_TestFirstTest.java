// ============================================================
// Ontario Tech University | Student Learning Support (SLS)
// Teaching and Learning Centre · Coding and Programming
// ------------------------------------------------------------
// File:        Step4_TestFirstTest.java
// Topic:       Testing with JUnit
// Course:      CSCI 2020U
// Description: Test-driven development: the tests for
//              averageDroppingLowest() are written first, watched
//              failing, and then the method is written to pass them.
// Author:      Benjamin D. Fedoruk
// Contact:     Benjamin.Fedoruk@ontariotechu.ca
// Created:     2026-12-22
// License:     SPDX-License-Identifier: MIT  (see LICENSE)
//
// This is a learning resource, not an assignment solution.
// Do not submit it, or adapt it and submit it, as your own work.
// ============================================================

package junitworkshop;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Run just this step with:
//
//     mvn test -Dtest=Step4_TestFirstTest
//
// TEST-DRIVEN DEVELOPMENT (TDD) flips the usual order:
//
//   RED:      write a test for behaviour that doesn't exist yet,
//             and watch it fail.
//   GREEN:    write the simplest code that makes it pass.
//   REFACTOR: tidy the code up, re-running the tests to make sure
//             you didn't break anything.
//
// Writing the test first forces you to decide what the method should
// DO before you get lost in HOW. And when the tests go green, you
// know you're done.
//
// THE FEATURE: averageDroppingLowest() drops the single lowest mark
// and averages the rest (like a course that drops your worst quiz).
//   - It needs at least two marks.
//   - If the lowest mark appears twice, only ONE copy is dropped.
//   - It must not change the array it was given.
// In the starter code it just returns 0.0 for everything.
//
// Write these tests BEFORE touching the method.

class Step4_TestFirstTest {

    private GradeCalculator calc;

    @BeforeEach
    void setUp() {
        calc = new GradeCalculator();
    }

    // The normal case: drop the 60, average 80 and 100.
    @Test
    void dropsTheLowestMark() {
        assertEquals(90.0, calc.averageDroppingLowest(new int[] {60, 80, 100}), 0.001);
    }

    // The lowest mark won't always be first. Code that just drops
    // marks[0] would pass the test above by luck, but not this one.
    @Test
    void lowestMarkCanBeAnywhere() {
        assertEquals(85.0, calc.averageDroppingLowest(new int[] {90, 80, 40}), 0.001);
    }

    // Edge case from the rules: a tie for lowest. Drop ONE 50, keep
    // the other: (50 + 90) / 2 = 70. Dropping both would give 90.
    @Test
    void aTieForLowestDropsOnlyOne() {
        assertEquals(70.0, calc.averageDroppingLowest(new int[] {50, 50, 90}), 0.001);
    }

    // Edge case: the smallest list allowed.
    @Test
    void twoMarksLeavesTheHigherOne() {
        assertEquals(88.0, calc.averageDroppingLowest(new int[] {88, 61}), 0.001);
    }

    // Bad input: one mark, so nothing would be left to average.
    @Test
    void oneMarkIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> calc.averageDroppingLowest(new int[] {75}));
    }

    // A rule that's easy to break by accident: a tempting solution is
    // to sort the array and skip the first element, but sorting the
    // CALLER'S array changes their data behind their back.
    // assertArrayEquals checks two arrays element by element.
    @Test
    void doesNotChangeTheMarksItWasGiven() {
        int[] marks = {90, 40, 70};
        calc.averageDroppingLowest(marks);
        assertArrayEquals(new int[] {90, 40, 70}, marks);
    }

    // RED: in the starter code, run this class now. Five tests fail,
    // but one passes before you've written a single line of the
    // method. Which one, and why? (Returning 0.0 never touches the
    // array, so "doesn't change the array" is true for free. A passing
    // test isn't proof the code is right; that's why you need several
    // different kinds of case.)
    //
    // GREEN: now write averageDroppingLowest in GradeCalculator.
    // Hint: one loop can find both the total and the lowest mark.
    //
    // REFACTOR: once it's green, is the code readable? Tidy it, then
    // run the WHOLE suite with plain "mvn test" to prove nothing else
    // broke.
}
