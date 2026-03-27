package poo.polinomio;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

public class PolinomioMap extends PolinomioAstratto {
	private Map<Monomio,Monomio> map=new TreeMap<>();
	
	public PolinomioMap factory() { return new PolinomioMap(); }
	
	public int size() { return map.size(); }
	
	public Iterator<Monomio> iterator(){ return map.values().iterator(); }
	
	public void add( Monomio m ) {
		if( m.coeff()==0 ) return;
		Monomio m1=map.get(m);
		if( m1==null ) map.put(m,m);
		else {
			m1=m1.add(m);
			if( m1.coeff()!=0 ) map.put(m1,m1);
			else map.remove(m);
		}
	}//add
	
}//PolinomioMap
