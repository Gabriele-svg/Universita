package poo.ricorsione;

public class TorriDiHanoi{
	
	public enum Pin { SX, CL, DX };
	
	private void sposta1disco( Pin da, Pin a ){
		System.out.println("Sposta un disco da "+da+" a "+a);
	}//sposta1disco
	
	private void muovi( int n, Pin sorg, Pin aus, Pin dest ){
		if( n==1 ) sposta1disco( sorg, dest );
		else{
			muovi( n-1, sorg, dest, aus );
			sposta1disco( sorg, dest );
			muovi( n-1, aus, sorg, dest );
		}
	}//muovi
	
	public void sposta( int n, Pin sorg, Pin aus, Pin dest ) {
		if( n<1 ) throw new IllegalArgumentException();
		muovi(n,sorg,aus,dest);
	}//sposta
	
	public static void main( String[] args ){
			new TorriDiHanoi().sposta(5, Pin.SX, Pin.CL, Pin.DX );
	}//main
}//TorriDiHanoi
