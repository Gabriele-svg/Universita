package poo.app;
import java.util.Scanner;

public class StatisticaVoti{
	public static void main( String[] args ){
		System.out.println("Statistica voti (tra 18 e 30) di un corso universitario");
		Scanner sc=new Scanner( System.in );
		System.out.print("Numero voti N:");
		final int N=sc.nextInt(); //Atteso >0
		int[] voti=new int[N];
		System.out.println("Ora fornisci "+N+" voti tra 18 e 30 uno per linea");
		for( int i=0; i<voti.length; ++i ){
			System.out.print("voti["+i+"]=");
			voti[i]=sc.nextInt(); sc.nextLine(); //controllare che il voto sia tra 18 e 30
		}
		int maxVoto=voti[0], minVoto=voti[0];
		for( int i=0; i<voti.length; ++i ){
			if( voti[i]>maxVoto ) maxVoto=voti[i];
			else if( voti[i]<minVoto ) minVoto=voti[i];
		}
		System.out.println("Voto Max="+maxVoto+" Voto Min="+minVoto);
                int moda=0, freqMax=0;
		for( int i=0; i<voti.length; ++i ){
			int f=1;
			for( int j=i+1; j<voti.length; ++j ){
				if( voti[j]==voti[i] ) ++f;
			}
			if( f>freqMax ){ moda=voti[i]; freqMax=f; }
		}
		System.out.println("Voto modale="+moda+" ripetuto "+freqMax+" volte");
		sc.close();
        }//main
}//StatisticaVoti