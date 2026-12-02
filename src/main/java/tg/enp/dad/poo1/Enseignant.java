/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.poo1;

/**
 *
 * @author USER
 */
public class Enseignant extends Personne{
    private String nom;
    private String prenom;
    private String age;
    private String specialite;

    public Enseignant() {
        
    }
    
    public Enseignant(String nom, String prenom, String age, String specialite) {
        super(nom, prenom, age);
        this.specialite = specialite;
    }
    
    public Enseignant(Enseignant e){
        this(e.nom , e.prenom , e.age , e.specialite);
    }
    
    public String getPresentation(){
        return "Je me nomme "
                + this.nom
                + " "
                + this.prenom
                + "."
                + "J'ai "
                + this.age
                + " ans. Ma Spécialité est "
                + this.specialite;
    }
}
