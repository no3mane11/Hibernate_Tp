package entities;

import java.util.Date;
import javax.persistence.*;

@Entity
@NamedNativeQuery(name = "findBetweenDateNative", query = "select * from machine where dateAchat between :d1 and :d2", resultClass = Machine.class)
@NamedQuery(name = "findBetweenDate", query = "from Machine where dateAchat between :d1 and :d2")
public class Machine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String ref;

    @Temporal(TemporalType.DATE)
    private Date dateAchat;

    @ManyToOne
    private Salle salle;

    // 1. Constructeur par défaut (obligatoire pour JPA)
    public Machine() {
    }

    // 2. Constructeur avec arguments (pour la création facile dans Test.java)
    // C'est celui-ci qui permet de résoudre l'erreur: Machine() cannot be applied to '(java.lang.String, java.util.Date, entities.Salle)'
    public Machine(String ref, Date dateAchat, Salle salle) {
        this.ref = ref;
        this.dateAchat = dateAchat;
        this.salle = salle;
    }

    // 3. Getters et Setters (pour résoudre toutes les erreurs de type 'Cannot resolve method...')

    // L'erreur 'Cannot resolve method 'getRef' in 'Machine'' est corrigée ici:
    public String getRef() {
        return ref;
    }

    public void setRef(String ref) {
        this.ref = ref;
    }

    // L'erreur 'Cannot resolve method 'getDateAchat' in 'Machine'' est corrigée ici:
    public Date getDateAchat() {
        return dateAchat;
    }

    public void setDateAchat(Date dateAchat) {
        this.dateAchat = dateAchat;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Salle getSalle() {
        return salle;
    }

    public void setSalle(Salle salle) {
        this.salle = salle;
    }
}