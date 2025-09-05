/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbuilder;

/**
 *
 * @author gustavo.6831
 */
public class CarroSimples implements BuilderCarro {
    private Carro carro;
    public CarroSimples(){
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
        carro.setCamera(false);        
    }
    @Override
    public void builderMilha(){
        carro.setMilha(false);
    }
    @Override
    public void builderRoda(){
        carro.setRoda(false);
    }
    @Override
    public void builderSom(){
        carro.setSom(true);
    }
    @Override
    public void builderTetoSolar(){
        carro.setTetoSolar(false);
    }
    @Override
    public void builderTrava(){
        carro.setTrava(false);
    }
    @Override
    public void builderVidroEletrico(){
        carro.setVidroEletrico(false);
    }
    public Carro getCarro(){
        return carro;
    }
}

