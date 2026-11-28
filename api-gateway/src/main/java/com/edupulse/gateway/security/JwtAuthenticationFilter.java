
package com.edupulse.gateway.security;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.web.server.ServerWebExchange;

import reactor.core.publisher.Mono;

@Component
public class JwtAuthenticationFilter implements GlobalFilter, Ordered {

    private final JwtService jwtService;

    public JwtAuthenticationFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    public Mono<Void> filter(
            ServerWebExchange exchange,
            GatewayFilterChain chain) {

        String path = exchange.getRequest()
                .getURI().getPath();

        // Allow authentication and health-check endpoints
        if (path.startsWith("/api/auth/")
                || path.startsWith("/api-docs/")
                || path.equals("/v3/api-docs")
                || path.startsWith("/v3/api-docs/")
                || path.equals("/swagger-ui.html")
                || path.startsWith("/swagger-ui/")
                || path.equals("/actuator/health")
                || path.equals("/actuator/info")) {

            return chain.filter(exchange);
        }

        // Read Authorization header
        String header = exchange.getRequest()
                .getHeaders()
                .getFirst(HttpHeaders.AUTHORIZATION);

        if (header == null || !header.startsWith("Bearer ")) {
            return unauthorized(exchange);
        }

        String token = header.substring(7);

        try {
            if (!jwtService.isTokenValid(token)) {
                return unauthorized(exchange);
            }

            String role = jwtService.extractRole(token);

            HttpMethod method = exchange.getRequest().getMethod();

            // ADMIN has full access
            if ("ADMIN".equals(role)) {
                return chain.filter(exchange);
            }

            // FACULTY permissions
            if ("FACULTY".equals(role)) {

                // Faculty can only view student records
                if (path.startsWith("/api/students")
                        && method == HttpMethod.GET) {
                    return chain.filter(exchange);
                }

                // Faculty can manage attendance and results
                if ((path.startsWith("/api/attendance")
                        || path.startsWith("/api/results"))
                        && (method == HttpMethod.GET
                        || method == HttpMethod.POST
                        || method == HttpMethod.PUT)) {

                    return chain.filter(exchange);
                }
            }

            // Reject users without permission
            return forbidden(exchange);

        } catch (Exception exception) {
            return unauthorized(exchange);
        }
    }

    private Mono<Void> unauthorized(ServerWebExchange exchange) {

        exchange.getResponse()
                .setStatusCode(HttpStatus.UNAUTHORIZED);

        return exchange.getResponse().setComplete();
    }

    private Mono<Void> forbidden(ServerWebExchange exchange) {

        exchange.getResponse()
                .setStatusCode(HttpStatus.FORBIDDEN);

        return exchange.getResponse().setComplete();
    }

    @Override
    public int getOrder() {
        return -1;
    }
}
