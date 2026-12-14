
package com.studentgrade;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class StudentGradeCalculatorTest {

    @Test
    public void testGradeA() {
        assertEquals("Grade A", getGrade(95));
    }

    @Test
    public void testGradeB() {
        assertEquals("Grade B", getGrade(85));
    }

    @Test
    public void testGradeC() {
        assertEquals("Grade C", getGrade(75));
    }

    public String getGrade(int marks) {

        if (marks >= 90) {
            return "Grade A";
        } 
        else if (marks >= 80) {
            return "Grade B";
        } 
        else if (marks >= 70) {
            return "Grade C";
        } 
        else {
            return "Fail";
        }
    }
}
