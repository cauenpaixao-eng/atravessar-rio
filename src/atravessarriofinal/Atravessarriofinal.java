/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package atravessarriofinal;

import java.util.Scanner;

/**
 *
 * @author Cauê Nogueira
 */
public class Atravessarriofinal {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
   String lobo, homem, bode, alface;
        String prientrega, segundaentrega, terceiraentrega, quartaentrega;
        boolean primeiraParte = true; boolean terceiraparte = true;
        boolean segundaparte = true;  boolean quartaparte = true;

        Scanner sc = new Scanner(System.in);

      
      
            //primeira condição
            while (primeiraParte){
                prientrega = "";
                System.out.println(prientrega);
                System.out.println("Você precisa levar as suas três cargas para o outro lado do rio,sendo elas:"
                + "um lobo\n um bode e um alface. Escolha um para atravessar");
      prientrega = sc.next();

              if (prientrega.equals ("lobo")){
                      System.out.println("PERDEU!.\n O bode comeu o alface");  

                          }else if (prientrega.equals("alface")){
                              System.out.println("PERDEU!.\n O lobo comeu o bode"); 

                              }else if (prientrega.equals("bode")){  
                                          break;
                                              } 

                                                else{
                                                    System.out.println("Opção invalida!");

                                                    }

                                                        }
   
                                                                    //segunda condição
                                                                while (segundaparte){
                                                            segundaentrega = "";
                                                        System.out.println("agora que o bode está do outro lado, o que vai fazer?:\n"
                                                        + "(1)volta para pegar o lobo e deixa junto com o bode; (2)volta para pegar o lobo e depois volta com o bode \n ou (3)volta para pegar o alface e deixa junto com o bode) ");
                                                    segundaentrega = sc.next();

                                                if (segundaentrega.equals ("3")){
                                            System.out.println("PERDEU!.\n O bode comeu o alface");  

                                        }else if (segundaentrega.equals("1")){
                                     System.out.println("PERDEU!.\n O lobo comeu o bode"); 

                                    }else if (segundaentrega.equals("2")){
                                
                            break;
                      } 

                else{
            System.out.println("Opção invalida!");

        }

    }
    
    
      //terceira condição
            while (terceiraparte){
                terceiraentrega = "";
                System.out.println("agora que voltou com o bode, o que vai fazer? \n (1) deixar o bode no inicio e voltar para buscar o lobo;"
                + "(2) deixar o bode no inicio e atravessar com o alface; ou (3) atravessar com o bode ");
      terceiraentrega = sc.next();

              if (terceiraentrega.equals ("1")){
                      System.out.println("PERDEU!.\n O bode comeu o alface");  

                          }else if (terceiraentrega.equals("3")){
                              System.out.println("PERDEU!.\n O lobo comeu o bode"); 

                              }else if (terceiraentrega.equals("2")){  
                                  System.out.println("boa!");
                                  break;
                                              } 

                                                else{
                                                    System.out.println("Opção invalida!");

                                                    }

                                                        }
   
                                                                    //quarta condição
                                                                while (quartaparte){
                                                            quartaentrega = "";
                                                            System.out.println(quartaentrega);
                                                        System.out.println("agora para finalizar, o que vai fazer:\n"
                                                        + "(1)deixar o alface e voltar para pegar o bode; (2) voltar para pegar o bode e deixar o alface; ou (3)seguir viajem ");
                                                    quartaentrega = sc.next();

                                                if (quartaentrega.equals ("3")){
                                            System.out.println("PERDEU!.\n não não");  

                                        }else if (quartaentrega.equals("2")){
                                     System.out.println("PERDEU!.\n falta algo"); 

                                    }else if (quartaentrega.equals("1")){
                                System.out.println("parabéns!!!!!!!!!!!!!!!!");  
                            
                        break;
                    } 

                else{
            

        }

    }
                                                               
                                                                
    
    
    
    }
}
