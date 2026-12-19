package io.github.siqueiracaiooo.helpdesk.organization;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Objects;


@Embeddable

public class TeamMembershipId implements Serializable {
    @Column(name = "user_id")
    private Long userId;

    @Column(name = "team_id")
    private Long teamId;

    public TeamMembershipId(Long userId, Long teamId) {
        this.userId = userId;
        this.teamId = teamId;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof TeamMembershipId other)){
            return false;
        }

        return Objects.equals(userId, other.userId)
                && Objects.equals(teamId, other.teamId);
    }

    @Override
    public int hashCode(){
        return Objects.hash(userId, teamId);
    }


    public TeamMembershipId(){
    }


    public Long getUserId() {
        return userId;
    }
    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getTeamId() {
        return teamId;
    }
    public void setTeamId(Long teamId) {
        this.teamId = teamId;
    }


}