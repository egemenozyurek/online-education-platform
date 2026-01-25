package com.platfom.core.logging;

public class DatabaseLogger extends Logger {
	@Override
	public void log(String data) {
        System.out.println("logged to Database " + data);
    }
}
