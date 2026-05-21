package com.bank.digital.transaction.s07_bai2.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    private String currentUserRole = "VIP"; // Giả lập user chỉ là VIP

    @Before("execution(* com.bank.digital.transaction.s07_bai2.service.ProductService.add*(..))")

    public void verifyUser(JoinPoint joinPoint) {

        if (!"ADMIN".equals(currentUserRole)) {
            throw new RuntimeException("Bạn k có quyền truy cập vào admin!");

        }

    }

}
