package com.example.customerdetails.config;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.DefaultParameterNameDiscoverer;
import org.springframework.core.ParameterNameDiscoverer;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.expression.EvaluationContext;
import org.springframework.expression.Expression;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.StandardEvaluationContext;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.time.Duration;

@Aspect
@Component
public class IdemopotentAspect {

    @Autowired
    private StringRedisTemplate stringRedisTemplate;
    private final SpelExpressionParser spelParser=new SpelExpressionParser();
    private final ParameterNameDiscoverer parameterNameDiscoverer=new DefaultParameterNameDiscoverer();

    @Around("@annotation(idempotent)")
    public Object handleIdempotent(ProceedingJoinPoint joinPoint, Idempotent idempotent){
        String lockKey=generateKey(joinPoint,idempotent.key());
        Boolean success = stringRedisTemplate.opsForValue().setIfAbsent(lockKey, "1", Duration.ofSeconds(idempotent.expirre()));
        if(Boolean.FALSE.equals(success)){
            throw new RuntimeException(idempotent.message());
        }
        try {
            return joinPoint.proceed();
        } catch (Throwable e) {
            stringRedisTemplate.delete(lockKey);
            throw new RuntimeException(e);
        }
    }

    private String generateKey(ProceedingJoinPoint joinPoint,String spelExpression){
        MethodSignature methodSignature= (MethodSignature) joinPoint.getSignature();
        Method method = methodSignature.getMethod();
        Object[] args = joinPoint.getArgs();
        @Nullable String[] parameterNames = parameterNameDiscoverer.getParameterNames(method);
        if(parameterNames==null  || parameterNames.length==0){
            return "idempotent:"+method.toString()+":"+System.currentTimeMillis()/1000;
        }
        EvaluationContext context=new StandardEvaluationContext();
        for (int i = 0; i < parameterNames.length; i++) {
            context.setVariable(parameterNames[i],args[i]);
        }

        Expression expression=spelParser.parseExpression(spelExpression);
        String uniqueKey=expression.getValue(context,String.class);
        if(uniqueKey==null){
            uniqueKey="null";
        }
        return "idempotent:"+method.getDeclaringClass().getName()+"."+method.getName()+":"+uniqueKey;
    }

}
