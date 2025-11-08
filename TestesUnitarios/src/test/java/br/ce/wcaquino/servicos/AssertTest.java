package br.ce.wcaquino.servicos;


import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;


public class AssertTest {
	
	
	@Test
	public void test() {
		assertTrue(true);
		assertFalse(false);
		
		assertEquals(1, 1);
		assertEquals(0.51, 0.51, 0.001);
		assertEquals(Math.PI, 3.14, 0.01);
		
	}
}
  