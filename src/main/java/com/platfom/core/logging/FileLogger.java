package com.platfom.core.logging;

public class FileLogger extends Logger {
	@Override
	public void log(String data) {
		System.out.println("logged to file: " + data);
	}
}
