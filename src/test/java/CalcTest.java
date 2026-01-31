import static org.junit.Assert.*;

import org.junit.Test;

public class CalcTest {

	@Test
	public void test() {
		Calc c = new Calc();
		int res = c.div(10,5);
		assertEquals(res,2);
	}

}
