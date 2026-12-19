package io.github.siqueiracaiooo.helpdesk.organization;
import io.github.siqueiracaiooo.helpdesk.usr.User;
import jakarta.persistence.*;

@Entity
@Table(name = "team_memberships")
public class TeamMembership {
    @EmbeddedId
    private TeamMembershipId id;

    @MapsId ("userId")
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @MapsId("teamId")
    @ManyToOne
    @JoinColumn(name = "team_id")
    private Team team;

    protected TeamMembership() {}

    @ManyToOne
    @JoinColumn(name = "team_role_id")
    private TeamRole teamRole;

    public TeamMembership(User user, Team team, TeamRole teamRole) {
        if (user == null || team == null || teamRole == null){
            throw new IllegalArgumentException("User, team and teamRole cannot be null");
        }

        if (user.getId() == null || team.getId() == null){
            throw new IllegalArgumentException("User and team must be persisted");
        }

        this.user = user;
        this.team = team;
        this.teamRole = teamRole;
        this.id = new TeamMembershipId(user.getId(), team.getId());
    }




    public TeamMembershipId getId() {
        return id;
    }
    public void setId(TeamMembershipId id) {
        this.id = id;
    }

    public Team getTeam() {
        return team;
    }
    public void setTeam(Team team) {
        this.team = team;
    }

    public User getUser() {
        return user;
    }
    public void setUser(User user) {
        this.user = user;
    }

    public TeamRole getTeamRole() {
        return teamRole;
    }
    public void setTeamRole(TeamRole teamRole) {
        this.teamRole = teamRole;
    }
}
