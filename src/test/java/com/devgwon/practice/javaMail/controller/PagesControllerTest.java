package com.devgwon.practice.javaMail.controller;

import com.devgwon.practice.javaMail.dto.PageSaveRequest;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@AutoConfigureMockMvc
@SpringBootTest
public class PagesControllerTest {

    @Autowired
    private MockMvc mock;

    @Autowired
    private ObjectMapper mapper;

    @DisplayName("page 저장 및 메일 전송 테스트")
    @Test
    void savePageAndSendMailTest() throws Exception {

        //given
        PageSaveRequest request = new PageSaveRequest();
        request.setAuthor("Test Author");
        request.setTitle("Test Title");
        request.setContent("Test Content");
        String reqString = mapper.writeValueAsString(request);

        //when + then
        MvcResult mvcResult = mock.perform(post("/api/test/save")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(reqString))
                .andExpect(status().isOk())
                .andReturn();

        System.out.println("mvcResult = " + mvcResult.toString());

//        String response = mvcResult.getResponse().getContentAsString(StandardCharsets.UTF_8);
//        ResponseVO responseVO = mapper.readValue(response, ResponseVO.class);
//        Assertions.assertThat(responseVO.get)


    }

}
