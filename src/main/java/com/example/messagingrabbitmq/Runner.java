package com.example.messagingrabbitmq;

import java.util.Scanner;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class Runner implements CommandLineRunner {

	private final RabbitTemplate rabbitTemplate;

	public Runner(RabbitTemplate rabbitTemplate) {
		this.rabbitTemplate = rabbitTemplate;
	}

    @Override
    public void run(String... args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Chat started");
        System.out.println("Type messages:");

        while (true) {

            String message = scanner.nextLine();

            rabbitTemplate.convertAndSend(
                    MessagingRabbitmqApplication.EXCHANGE_NAME,
                    "",
                    message
            );
        }
    }

}
