import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for StudentGrade using JUnit 5
 */
class StudentGradeTest {

    private StudentGrade studentGrade;

    @BeforeEach
    void setUp() {
        studentGrade = new StudentGrade();
    }

    @Test
    void testCalculateGrade_A() {
        assertEquals("A", studentGrade.calculateGrade(95), "Should return A for 95 marks");
    }

    @Test
    void testCalculateGrade_B() {
        assertEquals("B", studentGrade.calculateGrade(85), "Should return B for 85 marks");
    }

    @Test
    void testCalculateGrade_C() {
        assertEquals("C", studentGrade.calculateGrade(75), "Should return C for 75 marks");
    }

    @Test
    void testCalculateGrade_D() {
        assertEquals("D", studentGrade.calculateGrade(65), "Should return D for 65 marks");
    }

    @Test
    void testCalculateGrade_F() {
        assertEquals("F", studentGrade.calculateGrade(50), "Should return F for 50 marks");
    }

    @Test
    void testCalculateGrade_InvalidLow() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            studentGrade.calculateGrade(-5);
        });
        assertEquals("Invalid grade", exception.getMessage());
    }

    @Test
    void testCalculateGrade_InvalidHigh() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            studentGrade.calculateGrade(150);
        });
        assertEquals("Invalid grade", exception.getMessage());
    }
}
