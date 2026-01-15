package com.example;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(RestApiController.class)
public class RestApiControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void testSayHiShahidYouDidIt() throws Exception {
        String result = this.mockMvc.perform(get("/api/sayHiShahidYouDidIt"))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();
        assertEquals("Hi Shahid, you did it!", result);
    }
}