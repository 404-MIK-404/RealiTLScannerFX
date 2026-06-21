package com.mik.scanner.reality.tls.fx.aspect;


import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.stream.Collectors;

@Slf4j
@Aspect
@Component
public class RealiTLScannerLogAspect {

    @Before("@annotation(com.mik.scanner.reality.tls.fx.aspect.annotation.LoggingBeforeTracking)")
    public void loggingBeforeTracking(final JoinPoint point) throws Throwable {}

    @Around("@annotation(com.mik.scanner.reality.tls.fx.aspect.annotation.LoggingAroundTracking)")
    public Object loggingAfter(final ProceedingJoinPoint point) throws Throwable {
        String nameMethod = point.getSignature().getName();
        String nameClass = point.getSignature().getDeclaringTypeName();
        MethodSignature signature = (MethodSignature) point.getSignature();
        Method method = signature.getMethod();

        String returnType = method.getReturnType().getSimpleName();
        Class<?>[] paramTypes = method.getParameterTypes();

        String params = Arrays.stream(paramTypes)
                .map(Class::getSimpleName)
                .collect(Collectors.joining(","));
        try {
            log.info("Start method {}({}) return {} from class {}", nameMethod, params, returnType,nameClass);
            Object proceed = point.proceed();
            log.info("End method {}({}) return {} from class {}", nameMethod, params, returnType,nameClass);
            return proceed;
        } catch (Throwable ex) {
            log.error("Error executing method {}({}) return {} from class {}", nameMethod, params, returnType,nameClass);
            throw ex;
        }
    }

    @AfterReturning("@annotation(com.mik.scanner.reality.tls.fx.aspect.annotation.LoggingAfterReturningTracking)")
    public void loggingAfterReturningTracking(final JoinPoint joinPoint) throws Throwable {}

    @AfterThrowing(
            pointcut = "@annotation(com.mik.scanner.reality.tls.fx.aspect.annotation.LoggingAfterThrowingTracking)",
            throwing = "exception"
    )
    public void loggingThrowingTracking(JoinPoint point, Throwable exception) throws Throwable {
        String nameMethod = point.getSignature().getName();
        String nameClass = point.getSignature().getDeclaringTypeName();
        MethodSignature signature = (MethodSignature) point.getSignature();
        Method method = signature.getMethod();

        String returnType = method.getReturnType().getSimpleName();
        Class<?>[] paramTypes = method.getParameterTypes();

        String params = Arrays.stream(paramTypes)
                .map(Class::getSimpleName)
                .collect(Collectors.joining(","));
        log.error("Error executing method {}({}) return {} from class {} ", nameMethod, params, returnType, nameClass, exception);
    }


}
