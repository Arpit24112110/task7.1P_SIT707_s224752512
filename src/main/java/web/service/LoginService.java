package web.service;

/**
 * Business logic to handle login functions.
 */
public class LoginService {

	public static boolean login(String username, String password, String dob) {

		if (username == null || password == null || dob == null) {
			return false;
		}

		username = username.trim();
		password = password.trim();
		dob = dob.trim();

		if (username.isEmpty() || password.isEmpty() || dob.isEmpty()) {
			return false;
		}

		if ("arpit".equals(username) &&
			"arpit_pass".equals(password) &&
			"2003-11-19".equals(dob)) {
			return true;
		}

		return false;
	}
}