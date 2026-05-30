package com.mik.scanner.reality.tls.fx.config;


import com.mik.scanner.reality.tls.fx.i18n.BindingStrategyI18n;
import com.mik.scanner.reality.tls.fx.service.SessionService;
import com.mik.scanner.reality.tls.fx.session.UserSession;
import com.mik.scanner.reality.tls.fx.store.SessionStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.zeroturnaround.exec.ProcessExecutor;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Configuration
@EnableAspectJAutoProxy
public class SpringFxConfig {

    @Bean
    public Map<Class<?>, BindingStrategyI18n> bindingStrategies(List<BindingStrategyI18n> processors) {
        return processors.stream().collect(Collectors.toMap(BindingStrategyI18n::type, Function.identity()));
    }

    @Bean
    public ProcessExecutor processExecutor() {
        return new ProcessExecutor();
    }

    @Bean
    public SessionService sessionService(SessionStore sessionStore, UserSession session) {
        return new SessionService(sessionStore,session);
    }

    @Bean
    public UserSession session(SessionStore sessionStore) {
        return sessionStore.loadSession();
    }

}
