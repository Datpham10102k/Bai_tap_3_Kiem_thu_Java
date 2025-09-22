import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FizzBuzzTranslateTest {

    @Test
    void fizzBuzzDivisibleBy3() {
        assertEquals("Fizz", FizzBuzzTranslate.fizzBuzz(9));
    }
    @Test
    void fizzBuzzDivisibleBy5() {
        assertEquals("Buzz", FizzBuzzTranslate.fizzBuzz(10));
    }
    @Test
    void fizzBuzzDivisibleBy3And5() {
        assertEquals("FizzBuzz", FizzBuzzTranslate.fizzBuzz(15));
    }
    @Test
    void fizzBuzzContain3() {
        assertEquals("Fizz", FizzBuzzTranslate.fizzBuzz(13));
    }
    @Test
    void fizzBuzzContain5() {
        assertEquals("Buzz", FizzBuzzTranslate.fizzBuzz(52));
    }
    @Test
    void fizzBuzzNormalNumber() {
        assertEquals("hai", FizzBuzzTranslate.fizzBuzz(2));
    }
    @Test
    void fizzBuzzTwoDigitNumber() {
        assertEquals("hai sáu", FizzBuzzTranslate.fizzBuzz(26));
    }
}