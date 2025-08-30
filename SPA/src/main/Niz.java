package main;

import labis.cvorovi.CvorJSListe;
import labis.exception.LabisException;
import labis.niz.ANiz;

public class Niz extends ANiz {
	
	public void ispisiNiz() throws LabisException {
		if(niz == null || niz.length == 0)
			throw new LabisException("Greska");
		for(int i = 0; i < niz.length; i++) {
			System.out.print(niz[i] + " ");
			
		}
		System.out.println();
	}
	
	
	public double prosek() throws LabisException{
		if(niz == null || niz.length == 0)
			throw new LabisException("Greska");
		int zbir = 0;
		for(int i = 0; i < niz.length; i++) {
			zbir += niz[i];
		}
		return (double) zbir/niz.length;
	}
	
	
	 public void invertuj() throws LabisException{
		 if(niz == null)
			 throw new LabisException("Prazan niz");
		 int pom;
		 for(int i = 0; i < niz.length/2; i++) {
			 pom = niz[i];
			 niz[i] = niz[niz.length - 1 - i];
			 niz[niz.length - 1 - i] = pom;
		 }
	 }
	 
	 public void sortirajRastuce() throws LabisException {
		 if(niz == null)
			 throw new LabisException("Greska");
		 
		 for(int i = 0; i < niz.length - 1; i++) {
			 for(int j = i + 1; j < niz.length; j++) {
				 if(niz[i] > niz[j]) {
					 int pom = niz[i];
					 niz[i] = niz[j];
					 niz[j] = pom;
				 }
			 }
		 }
	 }
	 
	 public void negativniPozitivni() throws LabisException {
		 if(niz == null || niz.length == 0)
			 throw new LabisException("Greska");
		 
		 int poslednjiIndeks = 0;
		 for(int i = 0; i < niz.length; i++) {
			 if(niz[i] < 0) {
				 int pom = niz[poslednjiIndeks];
				 niz[poslednjiIndeks++] = niz[i];
				 niz[i] = pom;
			 }
		 }
	 }
	 
	 
	 @Override
	public int[] spojiDva(int[] a, int[] b) throws LabisException {
		 int n1, n2;
		 if(a == null) {
			 n1 = 0;
		 }
		 else
			 n1 = a.length;
		 if(b == null)
			 n2 = 0;
		 else
			 n2 = b.length;
		 
		 int niz[] = new int[n1+n2];
		 int i = 0, j = 0, indeks = 0;
		 while(i != n1 && j != n2) {
			 if(a[i] < b[j]) {
				 niz[indeks++] = a[i++];
			 }else {
				 niz[indeks++] = b[j++];
			 }
		 }
		 
		 while(i != n1) {
			 niz[indeks++] = a[i++];
		 }
		 while(j != n2) {
			 niz[indeks++] = b[j++];
		 }
		 
		 
		 return niz;
	 }
	 
	 public int maxRazlikaDvaSusedna() throws LabisException {
		 if(niz == null ||niz.length < 2)
			 throw new LabisException("Greska");
		 
		 int max = Integer.MIN_VALUE;
		 for(int i = 0; i < niz.length - 1; i++) {
			 if(niz[i] < niz[i + 1] && niz[i + 1] - niz[i] > max) {
				 max = niz[i+1] - niz[i];
			 }
		 }
		 if(max == Integer.MIN_VALUE)
			 throw new LabisException("Greska");
		 
		 return max;
	 }
	 
	 public int maxRazlikaBiloKojaDva() throws LabisException{
		 if(niz == null || niz.length < 2)
			 throw new LabisException("Greska");
		 
		 int max = Integer.MIN_VALUE;
		 for(int i = 0; i < niz.length - 1; i++) {
			 for(int j = i + 1; j < niz.length; j++) {
				 if(niz[i] > niz[j] && niz[i] - niz[j] > max) {
					 max = niz[j] - niz[i];
				 }
			 }
			 
		 }
		 
		 if(max == Integer.MIN_VALUE)
			 throw new LabisException("Greska");
		 
		 return max;
		 
	 }
	 
	 public int faliPrviNacin() {
		 int zbir = 0;
		 for(int i = 0; i < niz.length; i++) {
			 zbir += niz[i];
		 }
		 return (100*101/2) - zbir;
	 }
	 
	 
	 public int faliDrugiNacin() throws LabisException {
		 if(niz[0] != 1) {
			 return 1;
		 }
		 for(int i = 0; i < niz.length - 1; i++) {
			 if(niz[i+1] - niz[i] > 1) {
				 return niz[i]++;
			 }
		 }
		 if(niz[niz.length-1] != 100) {
			 return 100;
		 }
		 throw new LabisException("Greska");
	 }
	
	
	public int duzinaNajduzegNeopadajuceg() {
		int brojac = 1, max = Integer.MIN_VALUE;
		for(int i = 0; i < niz.length -1; i++) {
			if(niz[i] <= niz[i + 1]) {
				brojac++;
			}else {
				if(brojac > max)
					max = brojac;
				brojac = 1;
			}
		}
		return max;
	}
	
	
	public void zameniPorizvodomSuseda() throws LabisException{
		if(niz == null || niz.length == 1)
			throw new LabisException("Greska");
		
		int tekuci;
		int prethodni = niz[0];
		
		for(int i = 0; i < niz.length - 1; i++) {
			tekuci = niz[i];
			niz[i] = prethodni*niz[i+1];
			
			prethodni = tekuci;
		}
		niz[niz.length -1] *= prethodni;
	}
	
	void rotirajJednoMestoDesno() {
		int pom = niz[niz.length - 1];
		for(int i = niz.length - 1; i > 0; i--) {
			niz[i] = niz[i-1];
		}
		niz[0] = pom;
	}
	
	public void pomeriKMesta(int k) {
		for(int i = 1; i <= k; i++) {
			rotirajJednoMestoDesno();
		}
	}
	
	public int brojPojavljivanja(int element) throws LabisException {
		if(niz == null)
			throw new LabisException("Greska");
		
		int brojac = 0;
		
		for(int i = 0; i < niz.length; i++) {
			if(niz[i] == element) {
				brojac++;
			}
		}
		
		return brojac;
	}
	
	public boolean postoji(int niz[], int element) {
		for(int i = 0; i < niz.length; i++) {
			if(niz[i] == element) {
				return true;
			}
		}
		return false;
	}
	
	public int brojBrojeva() throws LabisException {
		if(niz == null || niz.length == 0)
			return 0;
		
		int[] nizBezPonavljanja = new int[niz.length];
		int indeks = 0;
		for(int i = 0; i < niz.length; i++) {
			if(niz[i] == brojPojavljivanja(niz[i]) && !postoji(nizBezPonavljanja, niz[i])) {
				nizBezPonavljanja[indeks++] = niz[i];
			}
		}
		return indeks;
	}
	
	
	public boolean jeVeciJednakOdSvojihSledbenika(int indeks) {
		if(indeks == niz.length -1)
			return false;
		int elementNiza = niz[indeks];
		for(int i = indeks + 1; i < niz.length; i++) {
			if(elementNiza<niz[i]) {
				return false;
			}
		}
		return true;
	}
	
	public CvorJSListe vratiListuOdNiza() throws LabisException{
		if(niz == null || niz.length < 2)
			throw new LabisException("Greska");
		
		JSLista lista = new JSLista();
		for(int i = 0; i < niz.length; i++) {
			if(jeVeciJednakOdSvojihSledbenika(i)) {
				lista.dodajNaKraj(niz[i]);
			}
		}
		
		return lista.prvi;
	}
	
	public int vratiElementKojiSePonavlja1() throws LabisException {
		if(niz == null || niz.length == 0)
			throw new LabisException("Greska");
		
		if(niz.length == 1)
			return niz[0];
		
		
		for(int i = 0; i < niz.length; i++) {
			if(brojPojavljivanja(niz[i]) == 1) {
				return niz[i];
			}//manji broj poena, vise puta se prolazi kroz niz
		}
		
		throw new LabisException("Greska");
	}
	
	public int vratiElementKojiSePonavlja11() throws LabisException{
		if(niz == null || niz.length == 0)
			throw new LabisException("Greksa");
		
		if(niz.length == 1)
			return niz[0];
		
		//veci broj poena, jednom se prolazi kroz niz
		for(int i = 0; i < niz.length - 1; i+=2) {
			if(niz[i] != niz[i+1]) {
				return niz[i];
			}
		}
		
		if(niz[niz.length - 1] != niz[niz.length - 2]) {
			return niz[niz.length - 1];
		}
		throw new LabisException("Greska");
	}
	
}
