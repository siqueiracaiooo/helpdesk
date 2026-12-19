package io.github.siqueiracaiooo.helpdesk.organization;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface TeamRepository extends JpaRepository<TeamRole, Long> {

    Optional<Team> findByName(String name);

    Optional<Team> findByNameIgnoreCase(String name);

}
