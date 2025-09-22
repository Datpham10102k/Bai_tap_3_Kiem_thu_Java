public class FizzBuzzTranslate {
    public static String fizzBuzz(int number) {
        if (number <= 0 || number >= 100) {
            throw new IllegalArgumentException("Số chỉ từ 1 - 99");
        }
        boolean divisibleBy3 = number % 3 == 0;
        boolean divisibleBy5 = number % 5 == 0;
        boolean contain3 = String.valueOf(number).contains("3");
        boolean contain5 = String.valueOf(number).contains("5");

        if (divisibleBy3 && divisibleBy5) {
            return "FizzBuzz";
        }
        if (divisibleBy3 || contain3) {
            return "Fizz";
        }
        if (divisibleBy5 || contain5) {
            return "Buzz";
        }
        return readNumberInVietnamese(number);
    }
    private static String readNumberInVietnamese(int number) {
        String[] digit = {
                "không", "một", "hai", "ba", "bốn",
                "năm", "sáu", "bảy", "tám", "chín"
        };
        if (number < 10) {
            return digit[number];
        }
        int tens = number /10;
        int ones = number % 10;

        if (ones == 0) {
            return digit[tens] + "mười";
        }
        return digit[tens] + " " + digit[ones];
    }
}
