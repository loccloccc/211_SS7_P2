package com.bank.digital.transaction.s07_bai2;

import com.bank.digital.transaction.s07_bai2.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class S07Bai2Application implements CommandLineRunner {
    @Autowired
    private ProductService productService;

    public static void main(String[] args) {
        SpringApplication.run(S07Bai2Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        productService.addProduct("Laptop");
    }
}
