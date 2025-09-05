/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pbuilder;

/**
 *
 * @author gustavo.6831
 */
public class PBuilder {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //Carro c = new Carro() temos que preencher todos os atributos aqui
        //da muito trabalho nesni sendo só atributos, agora imagine com classes
        //herdadas e composições.....
        
        //podemos tirar o construtor e usar is sets e gets
        //ou ainda criar varios construtores, mesmo asssim o trablho vai ser parecido
        
        
        //Carro c = new Carro();
        //c.setCamera(true);
        //c.setMilha(false);
        //.... deu na mesma
       Diretor d1 = new Diretor(new CarroPrime());
       d1.construirCarro();
       Carro c1 = d1.getCarro();
       System.out.println(c1.toString());
       
       Diretor d2 = new Diretor (new CarroSimples());
       d2.construirCarro();
       Carro c2 = d2.getCarro();
       System.out.println(c2.toString());
       c2.setRoda(true);
       System.out.println(c2.toString());
        
    }
    
}
