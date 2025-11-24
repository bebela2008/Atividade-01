import java.util.*;
import java.lang.*;
import java.io.*;

class Main {
    public static void main(String[] args) {
        double nota1b1 = 10.0;
        double nota2b1 = 7.8;

        double mediab1 = (nota1b1 + nota2b1)/2;
     System.out.println("A média do primeiro bimestre é: " + mediab1);

        double nota1b2 = 8.0;
        double nota2b2 = 9.6;

        double mediab2 = (nota1b2 + nota2b2)/2;
     System.out.println("A média do segundo bimestre é: " + mediab2);
        
        double nota1b3 = 10.0;
        double nota2b3 = 10.0;

        double mediab3 = (nota1b3 + nota2b3)/2;
     System.out.println("A média do terceiro bimestre é: " + mediab3);
        
        double nota1b4 = 8.8;
        double nota2b4 = 10.0;

        double mediab4 = (nota1b4 + nota2b4)/2;
     System.out.println("A média do quarto bimestre é: " + mediab4);

        double medias1 = (mediab1 + mediab2)/2; 
     System.out.println("A média do primeiro semestre é: " + medias1);
        
        double medias2 = (mediab3 + mediab3)/2; 
     System.out.println("A média do segundo semestre é: " + medias2);

        double mediaanual = (medias1 + medias2)/2;
     System.out.println("A média anual é: " + mediaanual);
        
    }

}