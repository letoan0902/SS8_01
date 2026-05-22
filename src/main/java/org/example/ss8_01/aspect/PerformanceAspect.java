package org.example.ss8_01.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceAspect {

    @Around("execution(* org.example.ss8_01.service.ProductService.inspectInventory(..)) && args(username, role)")
    public Object trackPerformance(ProceedingJoinPoint joinPoint, String username, String role) throws Throwable {
        long startTime = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;
        System.out.println("Performance Tracking: inspectInventory executed in " + duration + " ms");
        return result;
    }
}
