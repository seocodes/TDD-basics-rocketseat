package com.demo.meetupmanager.controller;

import com.demo.meetupmanager.controller.dto.RegistrationDTO;
import com.demo.meetupmanager.controller.web.RegistrationController;
import com.demo.meetupmanager.model.Registration;
import com.demo.meetupmanager.service.RegistrationService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.BDDMockito;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.testcontainers.shaded.com.fasterxml.jackson.databind.ObjectMapper;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@ExtendWith(SpringExtension.class)
@ActiveProfiles("test")   // mostrar que é um perfil de testes
@WebMvcTest(controllers = {RegistrationController.class})
@Import(RegistrationControllerTest.TestConfig.class)
@AutoConfigureMockMvc
public class RegistrationControllerTest {

    static String REGISTRATION_API = "/api/registration";

    @Autowired
    MockMvc mockMvc; // classe auxiliar para simular a camada externa

    @MockBean
    RegistrationService registrationService;

    @Test
    @DisplayName("Should create a registration successfully")
    public void createRegistration() throws Exception{
        // Cenário (A - Arrange)
        RegistrationDTO registrationDTOBuilder = createNewRegistration();
        Registration savedRegistration = Registration.builder()
                .id(101)
                .name("Augusto")
                .dateOfRegistration("12/10/2025")
                .registration("001")
                .build();

        // Execução (A - Act)

        //BDDMocktio também simula os comportamentos dos métodos (Behaviour)
        BDDMockito.given(registrationService.save(any(Registration.class))).willReturn(savedRegistration);

        String json = new ObjectMapper().writeValueAsString(registrationDTOBuilder);

        // Valida toda a requisição (rota, tipo do conteúdo (JSON), se aceita JSON e o conteúdo é um JSON)
        MockHttpServletRequestBuilder request = MockMvcRequestBuilders  //simulando a camada externa aqui!
                .post(REGISTRATION_API)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .content(json);

        // Verificação (A - Assert)
        mockMvc
                .perform(request)
                .andExpect(status().isCreated())
                .andExpect(jsonPath("id").value(101))
                .andExpect(jsonPath("name").value(registrationDTOBuilder.getName()))
                .andExpect(jsonPath("dateOfRegistration").value(registrationDTOBuilder.getDateOfRegistration()))
                .andExpect(jsonPath("registration").value(registrationDTOBuilder.getRegistration()));

    }

    private static RegistrationDTO createNewRegistration(){
        return RegistrationDTO.builder()
                .id(101)
                .name("Augusto")
                .dateOfRegistration("12/10/2025")
                .registration("001")
                .build();
    }

    @TestConfiguration
    static class TestConfig {
        @Bean
        public ModelMapper modelMapper() {
            return new ModelMapper();
        }
    }
}
