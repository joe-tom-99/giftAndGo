package org.gift.and.go.giftandgo;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.gift.and.go.giftandgo.model.CollectionType;
import org.gift.and.go.giftandgo.model.Order;
import org.gift.and.go.giftandgo.model.OrderType;
import org.gift.and.go.giftandgo.model.PreOrderRequest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Map;

@SpringBootTest
@AutoConfigureMockMvc
class PreOrderControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testCreatePreOrder_fullFlow() throws Exception {

        PreOrderRequest request = new PreOrderRequest();
        request.setSkuQuantityMap(
                Map.of("SH-S-BL", 3,
                        "TR-S-BK", 2));
        request.setCollectionType(CollectionType.TYPE_A);

        MvcResult mvcResult = mockMvc.perform(
                        post("/api/pre-order")
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(request))
                )
                .andExpect(status().isOk())
                .andReturn();

        // Convert JSON response → Order object
        String json = mvcResult.getResponse().getContentAsString();
        Order order = objectMapper.readValue(json, Order.class);
        Assertions.assertEquals(OrderType.PRE_ORDER, order.getOrderType());
        Assertions.assertEquals(2, order.getOrderItems().size());
    }
}
