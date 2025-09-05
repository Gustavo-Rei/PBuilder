/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbuilder;

/**
 *
 * @author gustavo.6831
 */
public class Diretor {
    private BuilderCarro builder;
    
    public Diretor (BuilderCarro builder){ //new carroPrime
        this.builder = builder;
    }
    public void construirCarro(){
        builder.builderCamera();
        builder.builderMilha();
        builder.builderRoda();
        builder.builderSom();
        builder.builderTetoSolar();
        builder.builderTrava();
        builder.builderVidroEletrico();
    }
    public Carro getCarro(){
        if(builder instanceof CarroPrime){
            return ((CarroPrime)builder).getCarro();
        }
        else if(builder instanceof CarroSimples){
            return ((CarroSimples)builder).getCarro();
        }else return null; 
    }
}
