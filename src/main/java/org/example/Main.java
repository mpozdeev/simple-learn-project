package org.example;

import org.example.config.AppConfig;
import org.example.core.BeanAnnotationProcessor;
import org.example.core.MyApplicationContext;
import org.example.model.Account;
import org.example.model.Person;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {

    private static final Logger log = LoggerFactory.getLogger(Main.class);

    static void main() {
        MyApplicationContext context = new MyApplicationContext();
        BeanAnnotationProcessor processor = new BeanAnnotationProcessor(context);
        processor.processConfigurationClass2(AppConfig.class);

        log.info("\nДоступные бины:");
        context.getAllBeans()
                .forEach((name, bean) ->
                        log.info("{} -> {}", name, bean.getClass().getSimpleName())
                );

        Account acc = (Account) context.getBean("account");
        acc.printHello();
        System.out.println("AccountId: " + acc.getAccountId()+" ownerId: " + acc.getOwnerId());

        Person pers = (Person) context.getBean("person");
        pers.printHello();
        System.out.println(pers.getId());

    }
}
