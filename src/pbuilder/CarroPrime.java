/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbuilder;

import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author gustavo.6831
 */
public class CarroPrime implements BuilderCarro{
    private Carro carro;
    public CarroPrime(){
        carro = new Carro();
        //jeito errado
        /*
        carro.setCamera(true);
        carro.setMilha(false);
        carro.setRoda(true);
        carro.setSom(true);
        carro.setTetoSolar(true);
        carro.setTrava(true);
        carro.setVidroEletrico(true);
        */
    }
    @Override
    public void builderCamera(){
        carro.setCamera(true);        
    }
    @Override
    public void builderMilha(){
        carro.setMilha(true);
    }
    @Override
    public void builderRoda(){
        carro.setRoda(true);
    }
    @Override
    public void builderSom(){
        carro.setSom(true);
    }
    @Override
    public void builderTetoSolar(){
        carro.setTetoSolar(true);
    }
    @Override
    public void builderTrava(){
        carro.setTrava(true);
    }
    @Override
    public void builderVidroEletrico(){
        carro.setVidroEletrico(true);
    }
    public Carro getCarro(){
        return carro;
    }
}
