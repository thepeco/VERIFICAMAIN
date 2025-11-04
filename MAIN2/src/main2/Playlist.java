/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main2;

import java.util.ArrayList;

/**
 *
 * @author pecorelli.davide
 */
public class Playlist {
    
    private String nome;
    private String proprietario;
    ArrayList <Brano> brani = new ArrayList <>();
    
   public Playlist(String name,String prop){
       this.nome=name;
       this.proprietario=prop;
   }
   
   public ArrayList <Brano> getBrani( ){
       
       return brani;
   }
    
    public ArrayList <Brano> aggiungi (Brano brano1){
        
        brani.add(brano1);
        return brani;
        
    }
    public ArrayList <Brano> rimuovi (Brano brano1){

        brani.remove(brano1);
        return brani;
        
    }
    
    @Override
    
    public String toString(){
        return "il nome della playlist: " + nome + " appartiene a: " + proprietario;
    }
    
    
    
    
    
}
