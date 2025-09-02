package com.ssp.shopping;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestOnline {
    public static void main(String[] args) {
        ApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml");

        Customer customer = (Customer) ctx.getBean("customer");
        customer.displayCustomer();
    }
}
