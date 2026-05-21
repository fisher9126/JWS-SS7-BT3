package re.bt3;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import re.bt3.service.BankService;

@SpringBootApplication
public class JwsSs7Bt3Application implements CommandLineRunner {

    @Autowired
    private BankService bankService;

    public static void main(String[] args) {
        SpringApplication.run(JwsSs7Bt3Application.class, args);
    }

    @Override
    public void run(String... args) {

        System.out.println(
                bankService.withdraw(5000, "123456")
        );

        System.out.println(
                bankService.transfer("Huy", 2000, "123456")
        );

        System.out.println(
                bankService.getBalance()
        );
    }
}