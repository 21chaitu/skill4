package com.klu;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AppTest {

    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext("beans.xml");

        StudentConstructor sc =
                context.getBean("StudentConstructor", StudentConstructor.class);
        sc.display();

        StudentSetter ss =
                context.getBean("StudentSetter", StudentSetter.class);
        ss.display();
    }
}