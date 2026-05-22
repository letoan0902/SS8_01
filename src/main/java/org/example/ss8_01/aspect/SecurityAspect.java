package org.example.ss8_01.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    @Before("execution(* org.example.ss8_01.service.ProductService.deleteProduct(..)) && args(id, username, role)")
    public void checkAdminRole(Long id, String username, String role) {
        if (!"ADMIN".equalsIgnoreCase(role)) {
            throw new SecurityException("Access denied. User " + username + " with role " + role + " is not authorized to delete products.");
        }
    }
}
