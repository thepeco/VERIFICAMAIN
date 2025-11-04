/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main3;
import java.util.ArrayList;

/**
 *
 * @author pecorelli.davide
 */
public class Docente {
    private String nome;
    private String materia;
    
    ArrayList <Aula> aule = new ArrayList <>();
    
    public Docente(String name, String mat){
        this.nome=name;
        this.materia=mat;
    }
    
    public ArrayList <Aula> assegnaAula(Aula aula1){
       
        aule.add(aula1);
        return aule;
    }
    
    public ArrayList <Aula> rimuoviAula(){
      
        return aule;
    }
    
    
    @Override
    
    public String toString(){
        
        return "docente è: " + nome + "materia: " + materia + "aula: " + aule;
    }
}
