/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbuilder;

/**
 *
 * @author gustavo.6831
 */
public class Carro {
    private boolean roda;
    private boolean tetoSolar;
    private boolean vidroEletrico;
    private boolean camera;
    private boolean milha;
    private boolean trava;
    private boolean som;
    /*
    public Carro(boolean roda, boolean tetoSolar, boolean vidroEletrico, boolean camera, boolean milha, boolean trava, boolean som){
        this.roda = roda;
        this.tetoSolar = tetoSolar;
        this.vidroEletrico = vidroEletrico;
        this.camera = camera;
        this.milha = milha;
        this.trava = trava;
        this.som = som;
    }
    */

    public boolean isRoda() {
        return roda;
    }

    public void setRoda(boolean roda) {
        this.roda = roda;
    }

    public boolean isTetoSolar() {
        return tetoSolar;
    }

    public void setTetoSolar(boolean tetoSolar) {
        this.tetoSolar = tetoSolar;
    }

    public boolean isVidroEletrico() {
        return vidroEletrico;
    }

    public void setVidroEletrico(boolean vidroEletrico) {
        this.vidroEletrico = vidroEletrico;
    }

    public boolean isCamera() {
        return camera;
    }

    public void setCamera(boolean camera) {
        this.camera = camera;
    }

    public boolean isMilha() {
        return milha;
    }

    public void setMilha(boolean milha) {
        this.milha = milha;
    }

    public boolean isTrava() {
        return trava;
    }

    public void setTrava(boolean trava) {
        this.trava = trava;
    }

    public boolean isSom() {
        return som;
    }

    public void setSom(boolean som) {
        this.som = som;
    }

    @Override
    public String toString() {
        return "Carro{" + "roda=" + roda + ", tetoSolar=" + tetoSolar + ", vidroEletrico=" + vidroEletrico + ", camera=" + camera + ", milha=" + milha + ", trava=" + trava + ", som=" + som + '}';
    }
    
}
