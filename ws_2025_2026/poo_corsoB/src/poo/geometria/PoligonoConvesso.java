package poo.geometria;

public class PoligonoConvesso implements FiguraPiana{
	private Punto[] vertici;
	public PoligonoConvesso(Punto[] vertici) 
	{	this.vertici = vertici;
	} //costruttore
	
	public PoligonoConvesso(PoligonoConvesso p)
	{	for (int i = 0; i < p.vertici.length; i++)
		{	vertici[i] = p.vertici[i];
		}
	} //costruttore
	
	@Override
	public double perimetro()
	{	double perimetro = 0;
		for (int i = 0; i < vertici.length - 1; i++)
		{	perimetro += vertici[i].distanza(vertici[i + 1]);
		}
		perimetro += vertici[vertici.length - 1].distanza(vertici[0]);
		return perimetro;
	} //perimetro
	
	@Override
	public double area()
	{	int fine = vertici.length - 3;
		Punto verticeRiferimento = vertici[vertici.length - 2];
		double area = 0;
		for (int i = 0; i < fine; i++)
		{	Triangolo triangoloI = new Triangolo(vertici[i], vertici[i + 1], verticeRiferimento);
			area += triangoloI.area();
		}
		Triangolo ultimoTriangolo = new Triangolo(vertici[0], verticeRiferimento, vertici[vertici.length - 1]);
		area += ultimoTriangolo.area();
		return area;
	} //area
}
