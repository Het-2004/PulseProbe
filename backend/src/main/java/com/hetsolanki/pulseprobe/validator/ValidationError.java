package com.hetsolanki.pulseprobe.validator;

public enum ValidationError {

    NONE,

    EMPTY_URL,

    INVALID_SCHEME,

    INVALID_FORMAT,

    PRIVATE_IP,

    LOCALHOST,

    LOOPBACK,

    DNS_FAILURE

}