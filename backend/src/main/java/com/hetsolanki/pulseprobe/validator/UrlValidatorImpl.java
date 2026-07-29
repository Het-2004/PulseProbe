package com.hetsolanki.pulseprobe.validator;

import org.springframework.stereotype.Component;

import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;

@Component
public class UrlValidatorImpl implements UrlValidator {

    @Override
    public ValidationResult validate(String url) {

        if (url == null || url.isBlank()) {
            return ValidationResult.builder()
                    .valid(false)
                    .error(ValidationError.EMPTY_URL)
                    .message("URL is required.")
                    .build();
        }

        URI uri;

        try {
            uri = new URI(url);
        } catch (URISyntaxException ex) {
            return ValidationResult.builder()
                    .valid(false)
                    .error(ValidationError.INVALID_FORMAT)
                    .message("Invalid URL format.")
                    .build();
        }

        String scheme = uri.getScheme();

        if (scheme == null ||
                !(scheme.equalsIgnoreCase("http")
                        || scheme.equalsIgnoreCase("https"))) {

            return ValidationResult.builder()
                    .valid(false)
                    .error(ValidationError.INVALID_SCHEME)
                    .message("Only HTTP and HTTPS URLs are allowed.")
                    .build();
        }

        String host = uri.getHost();

        if (host == null || host.isBlank()) {

            return ValidationResult.builder()
                    .valid(false)
                    .error(ValidationError.INVALID_FORMAT)
                    .message("Invalid host.")
                    .build();
        }

        if (host.equalsIgnoreCase("localhost")) {

            return ValidationResult.builder()
                    .valid(false)
                    .error(ValidationError.LOCALHOST)
                    .message("localhost is not allowed.")
                    .build();
        }

        try {

            InetAddress address = InetAddress.getByName(host);

            if (address.isAnyLocalAddress()) {

                return ValidationResult.builder()
                        .valid(false)
                        .error(ValidationError.LOCALHOST)
                        .message("Local address is not allowed.")
                        .build();
            }

            if (address.isLoopbackAddress()) {

                return ValidationResult.builder()
                        .valid(false)
                        .error(ValidationError.LOOPBACK)
                        .message("Loopback address is not allowed.")
                        .build();
            }

            if (address.isSiteLocalAddress()) {

                return ValidationResult.builder()
                        .valid(false)
                        .error(ValidationError.PRIVATE_IP)
                        .message("Private IP addresses are not allowed.")
                        .build();
            }

        } catch (Exception ex) {

            return ValidationResult.builder()
                    .valid(false)
                    .error(ValidationError.DNS_FAILURE)
                    .message("Unable to resolve host.")
                    .build();

        }

        return ValidationResult.builder()
                .valid(true)
                .error(ValidationError.NONE)
                .message("Valid URL")
                .build();

    }

}