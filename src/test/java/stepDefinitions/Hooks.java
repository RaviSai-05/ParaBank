package stepDefinitions;

import java.io.IOException;
import io.cucumber.java.After;
import utilis.TextContextSetup;

public class Hooks {
public TextContextSetup textContextSetup;
	public Hooks(TextContextSetup textContextSetup) {
		// TODO Auto-generated constructor stub
		this.textContextSetup=textContextSetup;
	}
	@After
	public void  TearDown() throws IOException {
	
		textContextSetup.baseTest.TearDown();
	}
}