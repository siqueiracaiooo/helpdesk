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
}
