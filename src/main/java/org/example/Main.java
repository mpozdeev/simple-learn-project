package org.example;

import org.example.core.MyComponentScanner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class Main {

    private static final Logger log = LoggerFactory.getLogger(Main.class);

    static void main() {

        List<Class<?>> classes = MyComponentScanner.scanForConfigurationClasses("org.example.config");
        classes.forEach(System.out::println);

//        MyApplicationContext context = new MyApplicationContext();
//
//        BeanAnnotationProcessor processor = new BeanAnnotationProcessor(context);
//        processor.processConfigurationClass2(AppConfig.class);
//
//        log.info("\nДоступные бины:");
//        context.getAllBeans()
//                .forEach((name, bean) ->
//                        log.info("{} -> {}", name, bean.getClass().getSimpleName())
//                );
//
//        Account acc = (Account) context.getBean("account");
//        acc.printHello();
//        System.out.println("AccountId: " + acc.getAccountId()+" ownerId: " + acc.getOwnerId());
//
//        Person pers = (Person) context.getBean("person");
//        pers.printHello();
//        System.out.println(pers.getId());

    }
}
