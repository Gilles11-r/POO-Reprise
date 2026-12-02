/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.poo1;

/**
 *
 * @author USER
 */
public class Etudiant extends Personne{
    private int numeroDeCarte ;
    
    public Etudiant(){
        
    }

    public Etudiant(String nom, String prenom, String age, int numeroDeCarte) {
        super(nom, prenom, age);
        this.numeroDeCarte = numeroDeCarte;
    }
    
    public Etudiant(Etudiant e){
        this(e.nom , e.prenom, e.age, e.numeroDeCarte);
    }
    
    public String getPresentation(){
        return "Je me nomme "
                + this.nom
                + " "
                + this.prenom
                + "."
                + "J'ai "
                + this.age
                + " ans. Mon numéro de carte est : "
                + this.numeroDeCarte ;
    }
}
