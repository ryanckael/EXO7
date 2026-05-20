package org.exemple.exo6;

public class RobotNG extends Robot {

    public void tournerGauche(){

        tournerDroite();
        tournerDroite();
        tournerDroite();
    }

    public void avancer(int pas){

        for(int i = 0; i < pas; i++){
            avancer();
        }
    }

    public void reculer(){

        tournerDroite();
        tournerDroite();

        avancer();

        tournerDroite();
        tournerDroite();
    }
}