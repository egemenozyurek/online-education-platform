package com.platfom.core.logging;

public class MailLogger extends Logger {
	@Override
	public void log(String data) {
		System.out.println("Mail has been sent: " + data);
	}
}
