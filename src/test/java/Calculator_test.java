import com.example.calculator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class Calculator_test {
    private final calculator calc=new calculator();
    @Test void addsTwoNumbers(){
        assertEquals(15,calc.add(10,5));
    }
    @Test void divideNUmbers(){
        assertEquals(2.0,calc.divide(10,5));
    }
    @Test void divideByZeroThrows(){
        assertThrows(ArithmeticException.class,()->calc.divide(10,0));
    }

}
