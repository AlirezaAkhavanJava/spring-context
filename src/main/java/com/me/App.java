package com.me;


import com.me.containers.BugReport;
import com.me.containers.GreetController;
import com.me.oldPack.ProductController;
import com.me.oldPack.ProductService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    static void main(String[] args) {
        ApplicationContext context
                = new ClassPathXmlApplicationContext("applicationContext.xml");


    }
}
