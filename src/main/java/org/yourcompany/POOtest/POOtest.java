/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package org.yourcompany.POOtest;

import java.util.ArrayList;
import java.util.Scanner; 

public class POOtest {

    public static void main(String[] args) {
        Scanner teclat = new Scanner(System.in);
        
        
        ArrayList<Pregunta> preguntes = inicialitzarPreguntes();
        Test test = new Test(preguntes);

        int opcio = 0;

   
        while (opcio != 4) {
           
            System.out.println("Pregunta " + (test.getNumeroPregunta() + 1) + ": " + test.getEnunciatPreguntaActual());
            
            
            String[] opcions = test.getRespostesPreguntaActual();
            for (int i = 0; i < opcions.length; i++) {
                System.out.println(i + ". " + opcions[i]);
            }

            System.out.println("Tria una opció: (1)Endarrera - (2) Respondre - (3) Endavant - (4) Finalitzar");
            opcio = teclat.nextInt();

            if(opcio == 1){
                boolean possible= test.anarEndarrera();
                if(!possible){
                        System.out.println("NO POTS ANAR MÉS ENRERE");
                }
            }else if (opcio == 2){
                System.out.println("Introdueix el número de la resposta:");
                int resposta= teclat.nextInt();
                test.respondre(resposta);

            }else if(opcio == 3){
                boolean possible=test.anarEndavant();
                if(!possible){
                        System.out.println("NO POTS ANAR MÉS ENDAVANT");
                }
            }else if(opcio == 4){
                double nota=test.solucionarTest();
                System.out.println("LA TEVA PUNTUACIÓ ÉS DE: "+nota);
                System.out.println("NOTA FINAL: "+ (nota*10/preguntes.size()));
            }else{
                System.out.println("OPCIÓ NO VÀLIDA");
            }
        }
        
        
    } 

    public static ArrayList<Pregunta> inicialitzarPreguntes() {
        ArrayList<Pregunta> preguntes = new ArrayList<>();
        
        preguntes.add(new Pregunta("Qui va pintar el Guernica",
                new String[]{"Velàzquez", "Goya", "Picasso"}, 2));
        preguntes.add(new Pregunta("Qui va escriure Alicia al país de les meravelles",
                new String[]{"Grimm", "Stevenson", "Carrol"}, 2));
        preguntes.add(new Pregunta("Quina és la magnitud que relaciona espai i temps",
                new String[]{"velocitat", "temperatura", "pes"}, 0));
        preguntes.add(new Pregunta("Si el radi d'una circumferència és 4, el seu diàmetre és",
                new String[]{"4", "8", "12", "14"}, 1));
        preguntes.add(new Pregunta("Quants segons té 1 hora",
                new String[]{"420", "760", "3600"}, 2));
        preguntes.add(new Pregunta("Quin no és un llenguatge de programació",
                new String[]{"java", "php", "samsung"}, 2));
        preguntes.add(new Pregunta("Dins un termòmetre hi trobem",
                new String[]{"aigua", "aigua amb gas", "mercuri"}, 2));
        preguntes.add(new Pregunta("L'Acropolis es troba a",
                new String[]{"Atenes", "Roma", "París"}, 0));
        preguntes.add(new Pregunta("L'element químic amb símbol Fe és ",
                new String[]{"Estronci", "Ferro", "Feril·li"}, 1));
        preguntes.add(new Pregunta("La capital d'Estats Units és",
                new String[]{"Georgetown", "New York", "Washington"}, 2));
        
        return preguntes;
    } 

} 




