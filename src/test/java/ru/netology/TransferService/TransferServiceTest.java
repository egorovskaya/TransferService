package ru.netology.TransferService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import org.springframework.http.MediaType;

import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class TransferServiceTest {
    @Autowired
    private MockMvc mockMvc;


    @Test
    void testTransferSuccess() throws Exception {
        mockMvc.perform(post("/transfer/transfer")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"cardFromNumber\":\"1111222233334444\",\"cardFromValidTill\":\"12/28\",\"cardFromCVV\":\"321\",\"cardToNumber\":\"5555666677778888\",\"amount\":{\"value\":\"11\",\"currency\":\"643\"}}"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
                .andExpect(jsonPath("$.operationId").exists());
    }

    @Test
    void testTransferInvalidCardFromNumber() throws Exception {
        mockMvc.perform(post("/transfer/transfer")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"cardFromNumber\":\"1\",\"cardFromValidTill\":\"12/28\",\"cardFromCVV\":\"321\",\"cardToNumber\":\"5555666677778888\",\"amount\":{\"value\":\"11\",\"currency\":\"643\"}}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Неправильный номер Вашей карты"));
    }

    @Test
    void testTransferInvalidCardToNumber() throws Exception {
        mockMvc.perform(post("/transfer/transfer")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"cardFromNumber\":\"1111222233334444\",\"cardFromValidTill\":\"12/28\",\"cardFromCVV\":\"321\",\"cardToNumber\":\"5\",\"amount\":{\"value\":\"11\",\"currency\":\"643\"}}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Неправильный номер карты получателя"));
    }

    @Test
    void testTransferInvalidCVC() throws Exception {
        mockMvc.perform(post("/transfer/transfer")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"cardFromNumber\":\"1111222233334444\",\"cardFromValidTill\":\"12/28\",\"cardFromCVV\":\"1\",\"cardToNumber\":\"5555666677778888\",\"amount\":{\"value\":\"11\",\"currency\":\"643\"}}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("CVC2 / CVV2 обязателен для вашей карты"));
    }

    @Test
    void testTransferNegativeAmount() throws Exception {
        mockMvc.perform(post("/transfer/transfer")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"cardFromNumber\":\"1111222233334444\",\"cardFromValidTill\":\"12/28\",\"cardFromCVV\":\"321\",\"cardToNumber\":\"5555666677778888\",\"amount\":{\"value\":\"-100\",\"currency\":\"643\"}}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Сумма перевода должна быть больше 0"));
    }

    @Test
    void testConfirmSuccess() throws Exception {
        mockMvc.perform(post("/transfer/confirmOperation")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"operationId\":1,\"code\":\"1111\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.operationId").value("1"));
    }

    @Test
    void testConfirmException() throws Exception {
        mockMvc.perform(post("/transfer/confirmOperation")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"operationId\":1,\"code\":\"2\"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Неправильный код подтверждения"));
    }
}