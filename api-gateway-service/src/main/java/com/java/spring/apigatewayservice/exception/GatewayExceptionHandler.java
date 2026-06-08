package com.java.spring.apigatewayservice.exception;

import com.fasterxml.jackson.databind.ObjectMapper;

import com.java.spring.apigatewayservice.dto.ErrorResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.web.reactive.error.ErrorWebExceptionHandler;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;

import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.ResponseStatusException;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Component
@Order(-1)
@RequiredArgsConstructor
public class GatewayExceptionHandler
        implements ErrorWebExceptionHandler {

    private final ObjectMapper objectMapper;

    @Override
    public Mono<Void> handle(
            ServerWebExchange exchange,
            Throwable ex) {

        HttpStatus status =
                HttpStatus.INTERNAL_SERVER_ERROR;

        if (exchange.getResponse()
                .isCommitted()) {

            return Mono.error(ex);
        }

        if (ex instanceof UnauthorizedException) {

            status = HttpStatus.UNAUTHORIZED;
        }
        else if (ex instanceof ForbiddenException) {

            status = HttpStatus.FORBIDDEN;
        }
        else if (ex instanceof ServiceUnavailableException) {

            status = HttpStatus.SERVICE_UNAVAILABLE;
        }
        else if (ex instanceof ResponseStatusException responseStatusException) {

            status = resolveStatus(
                    responseStatusException
                            .getStatusCode()
            );
        }

        ErrorResponse response =
                ErrorResponse.builder()
                        .success(false)
                        .timestamp(LocalDateTime.now())
                        .status(status.value())
                        .error(status.name())
                        .message(resolveMessage(ex, status))
                        .path(
                                exchange.getRequest()
                                        .getPath()
                                        .value()
                        )
                        .build();

        exchange.getResponse()
                .setStatusCode(status);

        exchange.getResponse()
                .getHeaders()
                .setContentType(
                        MediaType.APPLICATION_JSON
                );

        try {

            byte[] bytes =
                    objectMapper
                            .writeValueAsBytes(response);

            return exchange.getResponse()
                    .writeWith(
                            Mono.just(
                                    exchange.getResponse()
                                            .bufferFactory()
                                            .wrap(bytes)
                            )
                    );

        } catch (Exception e) {

            return Mono.error(e);
        }
    }

    private HttpStatus resolveStatus(
            HttpStatusCode statusCode) {

        HttpStatus status =
                HttpStatus.resolve(
                        statusCode.value()
                );

        if (status == null) {

            return HttpStatus.INTERNAL_SERVER_ERROR;
        }

        return status;
    }

    private String resolveMessage(
            Throwable ex,
            HttpStatus status) {

        if (ex.getMessage() == null
                || ex.getMessage().isBlank()) {

            return status.getReasonPhrase();
        }

        return ex.getMessage();
    }
}
