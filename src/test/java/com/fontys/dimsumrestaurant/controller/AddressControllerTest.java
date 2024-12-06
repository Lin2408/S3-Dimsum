//package com.fontys.dimsumrestaurant.controller;
//
//import com.fontys.dimsumrestaurant.business.AddressUseCase;
//import com.fontys.dimsumrestaurant.business.DTO.AddressRequest;
//import com.fontys.dimsumrestaurant.business.DTO.AddressResponse;
//import com.fontys.dimsumrestaurant.business.exception.AddressNotFoundException;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
//import org.springframework.boot.test.mock.mockito.MockBean;
//import org.springframework.security.test.context.support.WithMockUser;
//import org.springframework.test.context.junit.jupiter.SpringExtension;
//import org.springframework.test.web.servlet.MockMvc;
//
//import static org.mockito.Mockito.*;
//import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
//import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
//
//@ExtendWith(SpringExtension.class)
//@WebMvcTest(AddressController.class)
//@AutoConfigureMockMvc(addFilters = false)
//@WithMockUser(username = "user", roles = {"Admin"})
//class AddressControllerTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @MockBean
//    private AddressUseCase addressUseCaseMock;
//
//    @Test
//    void createAddress_shouldCreateAndReturn201_WhenRequestValid() throws Exception {
//        AddressRequest expectedRequest = AddressRequest.builder()
//                .postCode("12345")
//                .city("Amsterdam")
//                .streetName("Main Street")
//                .streetNumber(10L)
//                .build();
//
//        AddressResponse expectedResponse = AddressResponse.builder()
//                .addressID(1L)
//                .postCode("12345")
//                .city("Amsterdam")
//                .streetName("Main Street")
//                .streetNumber(10L)
//                .build();
//
//        when(addressUseCaseMock.CreateAddress(expectedRequest)).thenReturn(expectedResponse);
//
//        mockMvc.perform(post("/Address")
//                        .contentType(APPLICATION_JSON_VALUE)
//                        .content("""
//                        {
//                          "postCode": "12345",
//                          "city": "Amsterdam",
//                          "streetName": "Main Street",
//                          "streetNumber": 10
//                        }
//                        """))
//                .andDo(print())
//                .andExpect(status().isCreated())
//                .andExpect(content().json("""
//                        {
//                          "addressID": 1,
//                          "postCode": "12345",
//                          "city": "Amsterdam",
//                          "streetName": "Main Street",
//                          "streetNumber": 10
//                        }
//                        """));
//
//        verify(addressUseCaseMock).CreateAddress(expectedRequest);
//    }
//
//}
