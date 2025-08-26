package com.redxun.gateway.filter;

import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

/**
 * @author abao
 * @since 2025/8/26
 */
@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class TokenRemoveFilter implements WebFilter {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();
        String path = request.getPath().toString();

        // 创建去除了Authorization头的新请求
        if (path.contains("/staticFiles/checking")) {
            ServerHttpRequest modifiedRequest = request.mutate()
                    .headers(headers -> headers.remove("Authorization"))
                    .build();

            // 使用修改后的请求继续处理
            return chain.filter(exchange.mutate().request(modifiedRequest).build());
        }

        return chain.filter(exchange);
    }
}
