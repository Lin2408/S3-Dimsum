package com.fontys.dimsumrestaurant.controller;

import com.fontys.dimsumrestaurant.business.DTO.AddressRequest;
import com.fontys.dimsumrestaurant.business.DTO.AddressResponse;
import com.fontys.dimsumrestaurant.business.exception.AddressNotFoundException;
import com.fontys.dimsumrestaurant.business.exception.UnauthorizedAccessException;
import com.fontys.dimsumrestaurant.business.impl.AddressUseCaseImpl;
import com.fontys.dimsumrestaurant.configuration.token.impl.AccessTokenEncoderDecoderImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.*;
import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(SpringExtension.class)
//@ContextConfiguration(classes = {AccessTokenEncoderDecoderImpl.class})
@WebMvcTest(AddressController.class)
//@Import(AddressController.class)
@Import({AccessTokenEncoderDecoderImpl.class})
class AddressControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AddressUseCaseImpl addressUseCaseMock;

    @WithMockUser(username = "testUser", roles = {"CUSTOMER"})
    @Test
    void createAddress_shouldCreateAndReturn201_WhenRequestValid() throws Exception {
        AddressResponse mockedAddressResponse = AddressResponse.builder()
                .addressID(1L)
                .postCode("12345AB")
                .city("Amsterdam")
                .streetName("Main Street")
                .streetNumber(10)
                .build();

        when(addressUseCaseMock.CreateAddress(any(AddressRequest.class)))
                .thenReturn(mockedAddressResponse);

        mockMvc.perform(post("/Address")
                        .with(csrf())
                        .contentType(APPLICATION_JSON_VALUE)
                        .content("""
                        {
                          "postCode": "12345AB",
                          "city": "Amsterdam",
                          "streetName": "Main Street",
                          "streetNumber": 10
                        }
                        """))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(header().string("Content-Type", APPLICATION_JSON_VALUE))
                .andExpect(jsonPath("$.postCode").value("12345AB"))
                .andExpect(jsonPath("$.city").value("Amsterdam"))
                .andExpect(jsonPath("$.streetName").value("Main Street"))
                .andExpect(jsonPath("$.streetNumber").value(10))
                .andExpect(jsonPath("$.addressID").exists());

        verify(addressUseCaseMock).CreateAddress(any(AddressRequest.class));
    }

    @WithMockUser(username = "testUser", roles = {"CUSTOMER"})
    @Test
    void getAddressById_shouldReturnAddress_WhenAddressExists() throws Exception {
        AddressResponse mockedAddressResponse = AddressResponse.builder()
                .addressID(1L)
                .postCode("12345AB")
                .city("Amsterdam")
                .streetName("Main Street")
                .streetNumber(10)
                .build();

        when(addressUseCaseMock.GetAddressByID(1L)).thenReturn(mockedAddressResponse);

        mockMvc.perform(get("/Address/1")
                        .with(csrf()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.postCode").value("12345AB"));

        verify(addressUseCaseMock).GetAddressByID(1L);
    }

    @WithMockUser(username = "testUser", roles = {"CUSTOMER"})
    @Test
    void getAddressById_shouldReturnNotFoundWithMessage_WhenAddressDoesNotExist() throws Exception {
        String expectedMessage = "Address not found";

        when(addressUseCaseMock.GetAddressByID(1L))
                .thenThrow(new AddressNotFoundException(expectedMessage));

        mockMvc.perform(get("/Address/1")
                        .with(csrf()))
                .andExpect(status().isNotFound())
                .andDo(print());

        verify(addressUseCaseMock).GetAddressByID(1L);
    }

    @WithMockUser(username = "testUser", roles = {"ADMIN"})
    @Test
    void deleteAddress_shouldDeleteAndReturnNoContent_WhenAddressExists() throws Exception {
        doNothing().when(addressUseCaseMock).DeleteAddress(1L);

        mockMvc.perform(delete("/Address/1")
                        .with(csrf()))
                .andExpect(status().isNoContent());

        verify(addressUseCaseMock).DeleteAddress(1L);
    }

    @WithMockUser(username = "adminUser", roles = {"ADMIN"})
    @Test
    void updateAddress_shouldUpdateAndReturnOk_WhenAuthorized() throws Exception {
        AddressResponse mockedAddressResponse = AddressResponse.builder()
                .addressID(1L)
                .postCode("12345AB")
                .city("Amsterdam")
                .streetName("Main Street")
                .streetNumber(10)
                .build();

        when(addressUseCaseMock.UpdateAddress(anyLong(), anyLong(), any(AddressRequest.class)))
                .thenReturn(mockedAddressResponse);

        mockMvc.perform(put("/Address/1")
                        .with(csrf())
                        .param("userId", "1")
                        .contentType(APPLICATION_JSON_VALUE)
                        .content("""
                        {
                          "postCode": "12345AB",
                          "city": "Amsterdam",
                          "streetName": "Main Street",
                          "streetNumber": 10
                        }
                        """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.city").value("Amsterdam"));

        verify(addressUseCaseMock).UpdateAddress(anyLong(), anyLong(), any(AddressRequest.class));
    }


    @WithMockUser(username = "testUser", roles = {"CUSTOMER"})
    @Test
    void updateAddress_shouldReturnForbidden_WhenUnauthorized() throws Exception {
        when(addressUseCaseMock.UpdateAddress(anyLong(), anyLong(), any(AddressRequest.class)))
                .thenThrow(new UnauthorizedAccessException());

        mockMvc.perform(put("/Address/1")
                        .with(csrf())
                        .param("userId", "2")
                        .contentType(APPLICATION_JSON_VALUE)
                        .content("""
                        {
                          "postCode": "12345AB",
                          "city": "Amsterdam",
                          "streetName": "Main Street",
                          "streetNumber": 10
                        }
                        """))
                .andExpect(status().isForbidden());

        verify(addressUseCaseMock).UpdateAddress(anyLong(), anyLong(), any(AddressRequest.class));
    }














}
