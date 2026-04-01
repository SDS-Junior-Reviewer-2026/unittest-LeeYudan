import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CalculatorTest {
    @Mock
    Adder mockAdder;

    @InjectMocks
    Calculator calculator;

    @BeforeEach
    void setUp() {
        Adder mockAdder = mock(Adder.class);
        when(mockAdder.add(anyInt(), anyInt())).thenAnswer(invocation ->{
            int firstArgument = invocation.getArgument(0);
            int secondArgument = invocation.getArgument(1);
            return firstArgument + secondArgument;
        });
    }

    @Test
    void add() {
        Assertions.assertThat(calculator.add(3,2)).isEqualTo(5);
    }

    @Test
    void subtract() {
        Assertions.assertThat(calculator.subtract(3,2)).isEqualTo(1);
    }

    @Test
    void multiply() {
        Assertions.assertThat(calculator.multiply(3,2)).isEqualTo(6);

    }

}