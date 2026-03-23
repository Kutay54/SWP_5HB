package lambdaAusdrücke;

import java.util.function.DoubleSupplier;
import java.util.function.LongToDoubleFunction;
import java.util.function.UnaryOperator;

public class LambdaExpressionDevelop {

	
	DoubleSupplier ds = () -> Math.random();

	LongToDoubleFunction ltdf = x -> Math.sqrt(x);
	
	UnaryOperator<String> up = s -> s.toUpperCase();
	
}
