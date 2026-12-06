package nti.spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


public class Main {
    static void main() {


        ApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
        System.out.println(ctx.getBeansOfType(AccountService.class));
        AccountService service = (AccountService) ctx.getBean("accountServiceImpl");
        service.deposit("ADMIN", 200);
        service.invocationBypass();
        service.deposit("USER", 100);
        service.withdraw("ADMIN", 100);
        service.withdraw("ADMIN", 1000); // --> throws for insufficient funds
        service.withdraw("USER", 100);

         service.getBalance("USER");
    }
}
