package web.service;

import org.junit.Assert;
import org.junit.Test;

public class LoginServiceUnitTest {

	@Test
	public void testValidLogin() {
		Assert.assertTrue(LoginService.login("arpit", "arpit_pass", "2003-11-19"));
	}

	@Test
	public void testInvalidUsername() {
		Assert.assertFalse(LoginService.login("wrong", "arpit_pass", "2003-11-19"));
	}

	@Test
	public void testInvalidPassword() {
		Assert.assertFalse(LoginService.login("arpit", "wrong_pass", "2003-11-19"));
	}

	@Test
	public void testInvalidDob() {
		Assert.assertFalse(LoginService.login("arpit", "arpit_pass", "2000-01-01"));
	}

	@Test
	public void testEmptyUsername() {
		Assert.assertFalse(LoginService.login("", "arpit_pass", "2003-11-19"));
	}

	@Test
	public void testEmptyPassword() {
		Assert.assertFalse(LoginService.login("arpit", "", "2003-11-19"));
	}

	@Test
	public void testEmptyDob() {
		Assert.assertFalse(LoginService.login("arpit", "arpit_pass", ""));
	}

	@Test
	public void testNullUsername() {
		Assert.assertFalse(LoginService.login(null, "arpit_pass", "2003-11-19"));
	}

	@Test
	public void testNullPassword() {
		Assert.assertFalse(LoginService.login("arpit", null, "2003-11-19"));
	}

	@Test
	public void testNullDob() {
		Assert.assertFalse(LoginService.login("arpit", "arpit_pass", null));
	}
}