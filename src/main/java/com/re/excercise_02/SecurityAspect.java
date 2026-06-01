package com.re.excercise_02;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {
    private String currentUserRole = "VIP"; // Giả lập user hiện tại

    @Before("execution(* com.example.aopdemo.service.ProductService.add*(..))")
    public void verifyUser(JoinPoint joinPoint) {
        if (!"ADMIN".equals(currentUserRole)) {
            // Ném ra RuntimeException để chặn đứng luồng thực thi
            throw new RuntimeException("!! TRUY CẬP BỊ TỪ CHỐI !! User " + currentUserRole + " không có quyền thực hiện hành động này.");
        }
    }
}
