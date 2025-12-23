package ma.examen.model;

import java.time.LocalDate;

public class DossierAdministratif {
    private int id;
    private String numeroInscription;
    private LocalDate dateCreation;
    private Eleve eleve;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNumeroInscription() { return numeroInscription; }
    public void setNumeroInscription(String numeroInscription) {
        this.numeroInscription = numeroInscription;
    }

    public LocalDate getDateCreation() { return dateCreation; }
    public void setDateCreation(LocalDate dateCreation) {
        this.dateCreation = dateCreation;
    }

    public Eleve getEleve() { return eleve; }
    public void setEleve(Eleve eleve) { this.eleve = eleve; }
}
