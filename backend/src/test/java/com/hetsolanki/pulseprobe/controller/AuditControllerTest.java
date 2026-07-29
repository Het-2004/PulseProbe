package com.hetsolanki.pulseprobe.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hetsolanki.pulseprobe.dto.request.AuditRequest;
import com.hetsolanki.pulseprobe.dto.response.ApiResponse;
import com.hetsolanki.pulseprobe.dto.response.AuditResponse;
import com.hetsolanki.pulseprobe.service.AuditService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AuditController.class)
class AuditControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private AuditService auditService;

    @Test
    void shouldAuditUrlSuccessfully() throws Exception {

        AuditResponse response = AuditResponse.builder()
                .requestId("12345")
                .timestamp("2026-07-29T10:00:00Z")
                .url("https://example.com")
                .statusCode(200)
                .title("Example Domain")
                .responseTimeMs(150)
                .cached(false)
                .contentType("text/html")
                .contentLength(1256L)
                .server("nginx")
                .build();

        Mockito.when(auditService.audit(any(), any()))
                .thenReturn(response);

        AuditRequest request = new AuditRequest();
        request.setUrl("https://example.com");

        mockMvc.perform(post("/api/v1/audit")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.url").value("https://example.com"))
                .andExpect(jsonPath("$.data.statusCode").value(200))
                .andExpect(jsonPath("$.data.title").value("Example Domain"))
                .andExpect(jsonPath("$.data.cached").value(false));

    }

}