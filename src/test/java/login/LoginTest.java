package login;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest {
	
	@Test
	public void testValidLogin() {
		Assert.assertEquals(app.validate("admin", "admin123"),"Login Successful");
	}


@Test
public void testWrongPassword() {
	Assert.assertEquals(app.validate("admin", "wrongpass"),"Login Failed");
}

@Test
public void testWrongUser() {
	Assert.assertEquals(app.validate("wronguser", "admin123"),"Login Failed");
}
}

