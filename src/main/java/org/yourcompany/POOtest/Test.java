package org.yourcompany.POOtest;

import java.util.ArrayList;
import java.util.List;

public class Test {
    private List<Pregunta>preguntaarray=new ArrayList<Pregunta>();
    private int[] respostesusuari;
    private int preguntaactual;


    public Test(List<Pregunta> preguntaarray) {
        this.preguntaarray = preguntaarray;
        this.preguntaactual=0;
        this.respostesusuari=new int[preguntaarray.size()];
    }


    public String getEnunciatPreguntaActual(){
        return preguntaarray.get(preguntaactual).getEnunciat();
    }

    public String[] getRespostesPreguntaActual(){
        return preguntaarray.get(preguntaactual).getRespostes();
    }

    public int getNumeroPregunta(){
        return preguntaactual;
    }

    public void respondre(int resposta){
        respostesusuari[getNumeroPregunta()]=resposta;
        

    }

    public boolean anarEndavant(){
        if((preguntaactual+1)<preguntaarray.size()){
            preguntaactual++;
            return true;
        }else{
            return false;
        }
    }

    public boolean anarEndarrera(){
        if((preguntaactual-1)>=0){
            preguntaactual--;
            return true;
        }else{
            return false;
        }
    }

    public double solucionarTest(){
        double puntuació=0;


        for(int i=0; i<preguntaarray.size(); i++){

            if(respostesusuari[i]==preguntaarray.get(i).getCorrecta()){
            puntuació++;

        }

        }
        
        return puntuació;
    }



    
}
