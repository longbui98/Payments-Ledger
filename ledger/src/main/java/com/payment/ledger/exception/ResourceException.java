package com.payment.ledger.exception;

import lombok.Getter;
import lombok.NonNull;

@Getter
public class ResourceException extends RuntimeException{
    private String message;
    private Exception exception;

    public ResourceException(@NonNull String message, @NonNull Exception exception) {
        super(String.format("Error message %s, exception %s", message, exception));
    }

    public ResourceException(@NonNull String message) {
        super(String.format(message));
    }
}
