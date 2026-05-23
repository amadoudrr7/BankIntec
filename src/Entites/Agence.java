package Entites;

public class Agence {
    private int NumAgence;
    private String Nom;
    private String adresse;
    private String contact;
    private String email;
    private int NBP;

    public Agence(int numAgence, String nom, String adresse, String contact, String email, int NBP) {
        NumAgence = numAgence;
        Nom = nom;
        this.adresse = adresse;
        this.contact = contact;
        email= email;
        this.NBP = NBP;
    }

    public Agence(int numAgence) {
        NumAgence = numAgence;

    }

    public int getNumAgence() {
        return NumAgence;
    }

    public void setNumAgence(int numAgence) {
        NumAgence = numAgence;
    }

    public String getNom() {
        return Nom;
    }

    public void setNom(String nom) {
        Nom = nom;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getNBP() {
        return NBP;
    }

    public void setNBP(int NBP) {
        this.NBP = NBP;
    }
}
