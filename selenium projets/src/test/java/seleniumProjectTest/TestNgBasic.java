package seleniumProjectTest;

import org.testng.annotations.Test;

public class TestNgBasic {
	
	@Test(priority = 3)
	public void test() {
		System.out.println("nader");
	}
	@Test(priority = 1)
	public void test2() {
		System.out.println("yassine");
	}
	@Test(priority = 2)
	public void test3() {
		System.out.println("cyrine");
	}

}
