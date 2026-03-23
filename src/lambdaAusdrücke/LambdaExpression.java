package lambdaAusdrücke;

import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.Supplier;

import genericTypebounds.Rectangle;

public class LambdaExpression {
	
		Runnable run = () -> {for (int i = 0; i<10; i++);};
	
		//Runnable runnable = () -> {System.out.println("run");};
		
		ActionListener listener = (ActionEvent e) -> {System.out.println("actionPerfomed");};

		Supplier<String> supplier = () -> {return "k";};
		
		Consumer<Point> consumer = (Point t) -> {System.out.println("point");};
		
		Comparator<Rectangle> comparator = (Rectangle k1, Rectangle k2) -> {return 54;};
				
	}

