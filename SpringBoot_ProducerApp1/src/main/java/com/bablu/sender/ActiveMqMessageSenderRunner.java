package com.bablu.sender;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

@Component
public class ActiveMqMessageSenderRunner implements CommandLineRunner {

	@Autowired
	private JmsTemplate template;

	public ActiveMqMessageSenderRunner() {
		System.out.println("ActiveMqMessageSenderRunner.ActiveMqMessageSenderRunner()");
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("ActiveMqMessageSenderRunner.run()");

//		//using anonymous inner class logics
//		
//		
//		template.send("test1", new MessageCreator() {
//			
//			@Override
//			public Message createMessage(Session session) throws JMSException {
//				Message message=session.createTextMessage("Welcome Bro:"+new Date());
//				
//				return message;
//			}
//		});

		// using lambda style anonymous inner class
//
//		template.send("test1", ses->{
//			return ses.createTextMessage("from sender at:"+new Date());
//			
//			
//		});
//		

		// or

		// using lambda style anonymous inner class

		template.send("test1", ses -> ses.createTextMessage("Welcome Bro:" + new Date()));
		System.out.println("PPPPPPPPPPPPPPPPPPPP");

	}
}
