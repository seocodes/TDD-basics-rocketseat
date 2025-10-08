package com.demo.meetupmanager.service;

import com.demo.meetupmanager.model.Registration;
import com.demo.meetupmanager.repository.RegistrationRepository;
import com.demo.meetupmanager.service.impl.RegistrationServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(SpringExtension.class)
@ActiveProfiles("test")
@DataJpaTest
public class RegistrationServiceTest {

    // Sem @Autowired orque você vai criar manualmente com o mock do repositório
    RegistrationService registrationService;

    @MockBean  // mocka tanto a classe quanto as funcionalidades dela
    RegistrationRepository registrationRepository;

    // Para fazer uma limpeza toda vez que essa classe for executada (não dar overload nos testes)
    @BeforeEach
    public void setUp(){
        this.registrationService = new RegistrationServiceImpl(registrationRepository);
    }

    @Test
    @DisplayName("Should save an registration.")
    public void saveRegistration(){
        Registration registration = createValidRegistration();

        // Tudo isso conta como execução (A - Act)
        Mockito.when(registrationRepository.existsByRegistration(Mockito.anyString())).thenReturn(false);
        Mockito.when(registrationRepository.save(registration)).thenReturn(createValidRegistration());

        Registration savedRegistration = registrationService.save(registration);

        // Assertions (A - Assert)
        assertThat(savedRegistration.getId()).isEqualTo(101);
        assertThat(savedRegistration.getName()).isEqualTo("Augusto");
        assertThat(savedRegistration.getDateOfRegistration()).isEqualTo("04/04/2025");
        assertThat(savedRegistration.getRegistration()).isEqualTo("001");
    }

    // metodo auxiliar para criar entidades de teste (é bom fazer funções estáticas assim pois diminui complexidade/muitas linhas de código e promove reuso)
    private static Registration createValidRegistration(){
        return Registration.builder()
                .id(101)
                .name("Augusto")
                .dateOfRegistration("04/04/2025")
                .registration("001")
                .build();
    }
}
