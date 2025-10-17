package entities;

import java.util.List;
import javax.persistence.*;

@Entity
@Table(name = "salles")
public class Salle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String code;

    @OneToMany(mappedBy = "salle", fetch = FetchType.EAGER)
    private List<Machine> machines;

    // 1. Constructeur par défaut (obligatoire pour JPA)
    public Salle() {
    }

    // 2. Constructeur avec argument (pour la création facile dans Test.java)
    // C'est celui-ci qui permet de résoudre l'erreur: Salle() cannot be applied to '(java.lang.String)'
    public Salle(String code) {
        this.code = code;
    }

    // 3. Getters et Setters (pour résoudre toutes les erreurs de type 'Cannot resolve method...')

    // L'erreur 'Cannot resolve method 'getCode' in 'Salle'' est corrigée ici:
    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    // L'erreur 'Cannot resolve method 'getMachines' in 'Salle'' est corrigée ici:
    public List<Machine> getMachines() {
        return machines;
    }

    public void setMachines(List<Machine> machines) {
        this.machines = machines;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}