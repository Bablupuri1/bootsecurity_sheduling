package com.bablu.Reseiver;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Component
public class JmsMessageConsumer {

	public JmsMessageConsumer() {
		System.out.println("JmsMessageConsumer.JmsMessageConsumer()");
	}

	
	
	@JmsListener(destination = "test1")
	public void readMessage(String test)
	{
	System.out.println("Received Messege:"+test);
		
	}
}
