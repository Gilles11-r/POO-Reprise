/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.poo1;

/**
 *
 * @author USER
 */
public class Personne {
    protected String nom;
    protected String prenom;
    protected String age;
    
    public Personne(){
        
    }

    public Personne(String nom, String prenom, String age) {
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
    }
    
    public String getPresentation(){
        return "Je me nomme "
                + this.nom
                + " "
                + this.prenom
                +","
                +" J'ai "
                +this.age
                +" ans.";
    }
}
