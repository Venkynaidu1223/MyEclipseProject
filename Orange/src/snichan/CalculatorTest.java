package snichan;

public class CalculatorTest {

    Calculator calculator;

    @Before
    public void setUp() {
        calculator = new Calculator(); // Before each test
        System.out.println("Before Test");
    }

    @Test
    public void testAdd() {
        int result = calculator.add(10, 5);
        assertEquals(15, result); // Test case
        System.out.println("Test Add");
    }

    @Test
    public void testSubtract() {
        int result = calculator.subtract(10, 5);
        assertEquals(5, result); // Test case
        System.out.println("Test Subtract");
    }

    @After
    public void tearDown() {
        calculator = null; // After each test
        System.out.println("After Test");
    }
}
public class Calculator {
    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }
}


