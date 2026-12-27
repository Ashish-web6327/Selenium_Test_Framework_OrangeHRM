package com.orangehrm.utilities;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoggerManager {
	
	//Method to return a logger instance for the provided Class
	
	public static Logger getLogger(Class<?> clazz)
	{
		return LogManager.getLogger();
		
	}

}
