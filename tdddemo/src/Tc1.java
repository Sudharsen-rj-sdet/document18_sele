import static org.junit.Assert.*;

import org.junit.Test;

import calc.calc;

public class Tc1 {

	@Test
	public void test() {
		calc obj = new calc();
		int a=2,b=5,expected=7,actual;
		actual=obj.addNumbers(a,b);
		assertEquals(actual, expected);
		
	}

	
}