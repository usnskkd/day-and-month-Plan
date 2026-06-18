package com.example.plan;
/** @author PLanxuli */
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class WorkflowSmokeTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void employeePlanAndResultWorkflow() throws Exception {
        String employeeToken = login("emp01", "123456");
        String leaderToken = login("leader01", "123456");

        JsonNode planResponse = postJson("/api/plans",
                "{\"planType\":\"DAY\",\"title\":\"今日工作计划\",\"content\":\"完成客户资料整理和日报提交\",\"planDate\":\"2026-06-18\"}",
                employeeToken);
        Long planId = planResponse.at("/data/id").asLong();

        postJson("/api/plans/" + planId + "/approval",
                "{\"approved\":true,\"comment\":\"同意执行\"}",
                leaderToken,
                "APPROVED");

        JsonNode resultResponse = postJson("/api/results",
                "{\"planId\":" + planId + ",\"resultSummary\":\"已完成客户资料整理，并提交日报\",\"evidenceUrl\":\"https://example.com/file\"}",
                employeeToken,
                "SUBMITTED");
        Long resultId = resultResponse.at("/data/id").asLong();

        postJson("/api/results/" + resultId + "/acceptance",
                "{\"accepted\":true,\"comment\":\"成果符合要求\"}",
                leaderToken,
                "ACCEPTED");
    }

    private String login(String username, String password) throws Exception {
        String response = mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"" + username + "\",\"password\":\"" + password + "\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andReturn()
                .getResponse()
                .getContentAsString();
        return objectMapper.readTree(response).at("/data/token").asText();
    }

    private JsonNode postJson(String url, String body, String token) throws Exception {
        return postJson(url, body, token, null);
    }

    private JsonNode postJson(String url, String body, String token, String expectedStatus) throws Exception {
        String response = mockMvc.perform(post(url)
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(200))
                .andReturn()
                .getResponse()
                .getContentAsString();
        JsonNode json = objectMapper.readTree(response);
        if (expectedStatus != null) {
            org.assertj.core.api.Assertions.assertThat(json.at("/data/status").asText()).isEqualTo(expectedStatus);
        }
        return json;
    }
}
