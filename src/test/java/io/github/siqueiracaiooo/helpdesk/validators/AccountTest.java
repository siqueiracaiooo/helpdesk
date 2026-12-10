package io.github.siqueiracaiooo.helpdesk.validators;

import io.github.siqueiracaiooo.helpdesk.usr.User;
import io.github.siqueiracaiooo.helpdesk.usr.Account;
import io.github.siqueiracaiooo.helpdesk.usr.AccountType;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;

class AccountTest {
    private User createUser(){
        return new User(
                "Caio Siqueira",
                "35760401025",
                "27999999999",
                "caio.siqueira@email.com",
                null
        );
    }

    @Test
    void shouldCreateAccountWithValidData(){
        Account account = new Account(
                createUser(),
                "hashed_password",
                AccountType.USER
        );

        assertNotNull(account);
        assertEquals("hashed_password", account.getPasswordHash());
        assertEquals(AccountType.USER, account.getAccountType());
         assertTrue(account.isActive());
         assertNotNull(account.getUser());
    }

    @Test
    void shouldNotCreateAccountWithBlanPasswordHash(){
        assertThrows(IllegalArgumentException.class, ()->
                new Account(null, "hashed_password", AccountType.USER)
                );
    }

    @Test
    void shouldNotCreateAccountWithNullAccountType() {
        assertThrows(IllegalArgumentException.class, () ->
                new Account(createUser(), "hashed_password", null)
        );
    }

    @Test
    void shouldAllowAccountDeactivation() {
        Account account = new Account(
                createUser(),
                "hashed_password",
                AccountType.USER
        );

        account.setActive(false);

        assertFalse(account.isActive());

}
}