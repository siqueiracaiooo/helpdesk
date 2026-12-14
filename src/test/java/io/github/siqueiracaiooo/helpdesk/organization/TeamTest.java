package io.github.siqueiracaiooo.helpdesk.organization;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TeamTest {

    @Test
    void shouldCreateTeamWithValidData(){
        Team team = new Team("N1", null);

        assertNotNull(team);
        assertEquals("N1", team.getName());
        assertTrue(team.isActive());
        assertNull(team.getParentTeam());
    }

    @Test
    void shouldNotCreateTeamWithBlankName() {
        assertThrows(IllegalArgumentException.class, () ->
                new Team(" ", null));
    }

    @Test
    void shouldCreateSubTeam(){
        Team parent = new Team("Suporte", null);
        Team child = new Team("N1", parent);

        assertEquals(parent, child.getParentTeam());
    }

    @Test
    void shouldAllowTeamDeactivation(){
        Team team = new Team("N1", null);

        team.setActive(false);

        assertFalse(team.isActive());
    }

}