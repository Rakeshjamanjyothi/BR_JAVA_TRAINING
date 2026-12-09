
package com.banking.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @Before("execution(* com.banking.service.FundTransferService.transferFunds(..))")
    public void logBeforeTransfer(JoinPoint joinPoint) {

        System.out.println("\n========== AOP LOGGING ==========");

        System.out.println("Method Name: "
                + joinPoint.getSignature().getName());

        System.out.println("Fund transfer method is about to execute.");

        System.out.println("=================================");
    }
}
