package com.vidhi.project.uber.uberApp;

import com.vidhi.project.uber.uberApp.services.EmailSenderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@SpringBootTest
@Import(TestContainerConfiguration.class)
class UberAppApplicationTests {

    @Autowired
    private EmailSenderService emailSenderService;
	@Test
	void contextLoads() {

        emailSenderService.sendEmail("rwqtddn606@biomails.com","this is subject","this is body");
	}

}
