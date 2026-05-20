package org.exemple.exo6;

public class Robot {

    protected int x;
    protected int y;

    protected Direction direction;

    public Robot() {

        x = 0;
        y = 0;
        direction = Direction.NORD;
    }

    public void avancer(){

        switch (direction){

            case NORD -> y++;
            case SUD -> y--;
            case EST -> x++;
            case OUEST -> x--;
        }
    }

    public void tournerDroite(){

        switch (direction){

            case NORD -> direction = Direction.EST;
            case EST -> direction = Direction.SUD;
            case SUD -> direction = Direction.OUEST;
            case OUEST -> direction = Direction.NORD;
        }
    }
}