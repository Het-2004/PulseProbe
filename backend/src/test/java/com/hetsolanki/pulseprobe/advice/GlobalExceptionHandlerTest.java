package com.hetsolanki.pulseprobe.advice;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hetsolanki.pulseprobe.controller.AuditController;
import com.hetsolanki.pulseprobe.dto.request.AuditRequest;
import com.hetsolanki.pulseprobe.exception.InvalidUrlException;
import com.hetsolanki.pulseprobe.service.AuditService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AuditController.class)
@Import(GlobalExceptionHandler.class)
class GlobalExceptionHandlerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private AuditService auditService;

    @TestConfiguration
    static class Config {

        @Bean
        AuditService auditService() {
            return mock(AuditService.class);
        }
    }

    @Test
    void shouldReturnBadRequestForInvalidUrl() throws Exception {

        when(auditService.audit(any(), anyString()))
                .thenThrow(new InvalidUrlException("Invalid URL"));

        AuditRequest request = new AuditRequest();
        request.setUrl("invalid-url");

        mockMvc.perform(post("/api/v1/audit")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.error.message").value("Invalid URL"));

    }

}