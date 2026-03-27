package poo.geometria;

public interface FiguraSolida extends FiguraPiana //solidi che si poggiano sul piano x,y
{	double areaDiBase();
	double areaLaterale();
	double volume();
	default double perimetro() //implementazione di default di perimetro
	{	throw new UnsupportedOperationException(); //con questo dico che il perimetro di FiguraPiana non va chiamato nelle classi che implementano FiguraSolida
	}

} //FiguraSolida
