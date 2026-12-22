// ============================================================
// Ontario Tech University | Student Learning Support (SLS)
// Teaching and Learning Centre · Coding and Programming
// ------------------------------------------------------------
// File:        SetupCheckTest.java
// Topic:       Testing with JUnit
// Course:      CSCI 2020U
// Description: Run this before the workshop. One passing test means
//              Java, Maven and JUnit are all working.
// Author:      Benjamin D. Fedoruk
// Contact:     Benjamin.Fedoruk@ontariotechu.ca
// Created:     2026-12-22
// License:     SPDX-License-Identifier: MIT  (see LICENSE)
//
// This is a learning resource, not an assignment solution.
// Do not submit it, or adapt it and submit it, as your own work.
// ============================================================

package junitworkshop;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

// From the top folder of the project (the one with pom.xml in it), run:
//
//     mvn test -Dtest=SetupCheckTest
//
// The first run downloads JUnit, so give it a minute. You're ready
// when the output ends with:
//
//     Tests run: 1, Failures: 0, Errors: 0, Skipped: 0
//     BUILD SUCCESS

class SetupCheckTest {

    @Test
    void junitIsWorking() {
        assertTrue(true);
    }
}
