package poo.figure;

import poo.geometria.FiguraPiana;

public abstract class Figura implements FiguraPiana //classe astratta che non può essere istanziata con la new che ha qualche metodo astratto in ella
{
    private double dimensione;
    protected Figura( double dimensione ) 
    {	if( dimensione <= 0 ) throw new IllegalArgumentException();
    	this.dimensione = dimensione;
    }

    protected double getDimensione(){ return dimensione; }
    // i metodi astratti area() e perimetro() sono implementati in FiguraPiana
}//Figura;
//un interfaccia è un pacchetto di metodi;
