package com.demo.meetupmanager.repository;

import com.demo.meetupmanager.model.Registration;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import static org.assertj.core.api.Assertions.assertThat;

@ExtendWith(SpringExtension.class)
@ActiveProfiles("test")   // mostrar que é um perfil de testes
@DataJpaTest
public class RegistrationRepositoryTest {
    @Autowired
    TestEntityManager testEntityManager;

    @Autowired
    RegistrationRepository repository;

    @Test
    @DisplayName("Should return true when exists an registration already created.")
    public void returnTrueWhenRegistrationExists(){ // basicamente pra vlidar que não tem dois dados iguais no banco
        String registration = "123";

        Registration registration_class_attribute = createNewRegistration(registration);
        testEntityManager.persist(registration_class_attribute);

        boolean exists = repository.existsByRegistration(registration);

        assertThat(exists).isTrue();
    }

    @Test
    @DisplayName("Should return false when doesn't exists and registration_attrivute with a registration already created.")
    public void returnFalseWhenRegistrationExists(){
        String registration = "123";

        boolean exists = repository.existsByRegistration(registration);

        assertThat(exists).isFalse();
    }


    // metodo auxiliar para criar entidades de teste (é bom fazer funções estáticas assim pois diminui complexidade/muitas linhas de código e promove reuso)
    private static Registration createNewRegistration(String registration){
        return Registration.builder()
                .name("Augusto")
                .dateOfRegistration("04/04/2025")
                .registration(registration)
                .build();
    }
}
