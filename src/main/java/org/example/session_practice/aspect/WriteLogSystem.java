package org.example.session_practice.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Slf4j
@Component
public class WriteLogSystem {
//    @Pointcut(
//            "within(org.example.session_practice.service..*) && (" +
//                    "@annotation(org.springframework.web.bind.annotation.PostMapping) || " +
//                    "@annotation(org.springframework.web.bind.annotation.PutMapping))"
//    )
//    public void postAndPutInService() {
//    }

    @Before("execution(* org.example.session_practice.service.MaterialService.updateMaterial(..)) || (execution(* org.example.session_practice.service.MaterialService.addMaterial(..)))" )
    public void beforePostAndPutInService(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        LocalDateTime now = LocalDateTime.now();
        log.info("{} : Người dùng vừa gọi method {} ",now , methodName);
//        System.out.println("Người dùng vừa gọi method : " + methodName);
    }
}
