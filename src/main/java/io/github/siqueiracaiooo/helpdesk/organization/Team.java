package io.github.siqueiracaiooo.helpdesk.organization;
import jakarta.persistence.*;

@Entity
@Table(name="teams")

public class Team {

    @Id
    @GeneratedValue
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private boolean active = true;

    @ManyToOne
    @JoinColumn
    private Team parentTeam;

    protected Team(){
    }


    public Team(String name, Team parentTeam){
        setName(name);
        setParentTeam(parentTeam);
    }

    @ManyToOne
    @JoinColumns({
            @JoinColumn(
                    name = "leader_user_id",
                    referencedColumnName = "user_id"
            ),
            @JoinColumn(
                    name = "id",
                    referencedColumnName = "team_id",
                    insertable = false,
                    updatable = false
            )
    })
    private TeamMembership leader;



    public void setName(String name) {
        if (name == null || name.isBlank()){
            throw new IllegalArgumentException("name cannot be null or blank");
        }
        this.name = name;
    }
    public String getName() {
        return name;
    }

    public Long getId() {
        return id;
    }

    public void setParentTeam(Team parentTeam) {
        this.parentTeam = parentTeam;
    }
    public Team getParentTeam() {
        return parentTeam;
    }

    public boolean isActive() {
        return active;
    }
    public void setActive(boolean active) {
        this.active = active;
    }

    public TeamMembership getLeader() {
        return leader;
    }
    public void setLeader(TeamMembership leader) {
        if (leader != null) {
            Team leaderTeam = leader.getTeam();

            boolean sameTeam = leaderTeam == this ||
                    (leaderTeam != null &&
                            leaderTeam.getId() != null &&
                            this.id != null &&
                            leaderTeam.getId().equals(this.id));

            if (!sameTeam) {
                throw new IllegalArgumentException("Leader must belong to this team");
            }
        }
                this.leader = leader;
    }
}
