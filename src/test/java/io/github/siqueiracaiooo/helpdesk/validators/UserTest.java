package io.github.siqueiracaiooo.helpdesk.validators;

import io.github.siqueiracaiooo.helpdesk.usr.User;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Test
    void shouldCreateUserWithValidData(){
        User user = new User(
                "Caio Siqueira",
                "357.604.010-25", //CPF gerado para testes
                "27999999999",
                "caio.siqueira@email.com",
                "caio.empresa@email.com"
        );

        assertNotNull(user);
        assertEquals("Caio Siqueira", user.getName());
        assertEquals("35760401025", user.getCpf());//CPF gerado para testes
        assertEquals("caio.siqueira@email.com", user.getPersonalEmail());
        assertEquals("caio.empresa@email.com", user.getProfessionalEmail());
    }

    @Test
    void shouldNotCreateUserWithBlankName(){
        assertThrows(IllegalArgumentException.class, () ->
                new User(
                        "",
                        "35760401025",
                        "27999999999",
                        "caio.siqueira@email.com",
                        null
                )
        );
    }

    @Test
    void shouldCreateUserWithoutProfessionalEmail(){
        User user = new User(
                "Caio Siqueira",
                "35760401025",
                "27999999999",
                "caio.siqueira@email.com",
                null
        );

        assertNull(user.getProfessionalEmail());
    }

    @Test
    void shouldNotCreateUserWithInvalidCpf() {
        assertThrows(IllegalArgumentException.class, () ->
                new User(
                        "Caio Siqueira",
                        "12345678900",
                        "27999999999",
                        "caio.siqueira@email.com",
                        null
                )
        );
    }

    @Test
    void shouldNotCreateUserWithBlankPhoneNumber() {
        assertThrows(IllegalArgumentException.class, () ->
                new User(
                        "Caio Siqueira",
                        "35760401025",
                        " ",
                        "caio.siqueira@email.com",
                        null
                )
        );
    }

    @Test
    void shouldNotCreateUserWithInvalidPersonalEmail() {
        assertThrows(IllegalArgumentException.class, () ->
                new User(
                        "Caio",
                        "35760401025",
                        "27999999999",
                        "invalid_mail",
                        null)
                );
    }

    @Test
    void shouldNotCreateUserWithInvalidProfessionalEmail(){
        assertThrows(IllegalArgumentException.class, ()->
        new User(
                "Caio",
                "35760401025",
                "2799999999",
                "caio.siqueira@email.com",
                "invalid_mail")
    );

    }








}
