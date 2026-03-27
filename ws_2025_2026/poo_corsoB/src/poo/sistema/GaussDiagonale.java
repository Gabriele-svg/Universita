package poo.sistema;

import poo.util.Mat;

public class GaussDiagonale extends Gauss{
	public GaussDiagonale( double[][] a, double[] y ) {
		super(a,y);
	}
	@Override
	protected void triangolarizza() {
		super.triangolarizza();
		int n=getN();
		for( int j=0; j<n; ++j ) {
			//azzera coefficienti nella colonna j, dalla riga j-1 alla riga 0
			for( int i=j-1; i>=0; --i ) {
				if( !Mat.sufficientementeProssimi(a[i][j], 0D) ) {
					double coeff=a[i][j]/a[j][j];
					//sottrai dalla riga i-esima la riga j-esima moltiplicata per coeff
					for( int k=j; k<=n; ++k )
						a[i][k]=a[i][k]-a[j][k]*coeff;
				}
			}
		}
	}//triangolarizza
	
	protected double[] calcolaSoluzione() {
		int n=getN();
		double[] x=new double[n];
		for( int i=n-1; i>=0; --i ) {
			x[i]=a[i][n]/a[i][i];
		}
		return x;
	}//calcolaSoluzione
	
}//Gauss

