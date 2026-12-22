// ============================================================
// Ontario Tech University | Student Learning Support (SLS)
// Teaching and Learning Centre · Coding and Programming
// ------------------------------------------------------------
// File:        GradeCalculator.java
// Topic:       Testing with JUnit
// Course:      CSCI 2020U
// Description: Works out a student's average and letter grade from a
//              list of marks. This is the code under test: every test
//              in the workshop checks one of these methods.
// Author:      Benjamin D. Fedoruk
// Contact:     Benjamin.Fedoruk@ontariotechu.ca
// Created:     2026-12-22
// License:     SPDX-License-Identifier: MIT  (see LICENSE)
//
// This is a learning resource, not an assignment solution.
// Do not submit it, or adapt it and submit it, as your own work.
// ============================================================

package junitworkshop;

// Marks are whole numbers out of 100, passed in as an int[].
//
// Notice there's no main method. You don't need one to check that
// this class works: that's what the tests are for.

public class GradeCalculator {

    // ------------------------------------------------------------
    // Helper
    // ------------------------------------------------------------

    // Refuse anything that isn't a real list of marks. Throwing an
    // exception is better than quietly returning a wrong grade, and
    // in Step 3 you'll write tests that check these exceptions happen.
    private static void checkMarks(int[] marks) {
        if (marks == null || marks.length == 0) {
            throw new IllegalArgumentException("There must be at least one mark.");
        }
        for (int mark : marks) {
            if (mark < 0 || mark > 100) {
                throw new IllegalArgumentException(
                        "Each mark must be from 0 to 100, but got " + mark + ".");
            }
        }
    }

    // ------------------------------------------------------------
    // The methods being tested
    // ------------------------------------------------------------

    // The mean of the marks, as a percentage.
    // average({70, 85, 90}) is 81.666...
    public double average(int[] marks) {
        checkMarks(marks);
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        // Divide as doubles. With two ints, 245 / 3 would be 81, not
        // 81.67: Java throws away everything after the decimal point.
        return (double) total / marks.length;
    }

    // Turn a percentage into a letter grade on this scale:
    //
    //   80 and up: A     70 to under 80: B     60 to under 70: C
    //   50 to under 60: D     under 50: F
    public String letterGrade(double percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException(
                    "A percentage must be from 0 to 100, but got " + percent + ".");
        }
        if (percent >= 80) {
            return "A";
        } else if (percent >= 70) {
            return "B";
        } else if (percent >= 60) {
            return "C";
        } else if (percent >= 50) {
            return "D";
        } else {
            return "F";
        }
    }

    // The average after dropping the single lowest mark (some courses
    // drop your worst quiz). Needs at least two marks, since dropping
    // the only mark would leave nothing to average. If the lowest mark
    // appears more than once, only ONE copy is dropped.
    //
    // Written test-first in Step 4: the tests came before this code.
    public double averageDroppingLowest(int[] marks) {
        checkMarks(marks);
        if (marks.length < 2) {
            throw new IllegalArgumentException("Need at least two marks to drop one.");
        }
        int total = 0;
        int lowest = marks[0];
        for (int mark : marks) {
            total += mark;
            lowest = Math.min(lowest, mark);
        }
        // Take the lowest out of the total, and one out of the count.
        // The caller's array is never changed.
        return (double) (total - lowest) / (marks.length - 1);
    }
}
