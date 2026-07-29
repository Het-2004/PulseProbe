package com.hetsolanki.pulseprobe.validator;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ValidationResult {

    private boolean valid;

    private ValidationError error;

    private String message;

}