package main;

import labis.cvorovi.CvorJSListe;
import labis.exception.LabisException;
import labis.liste.AJSLista;

public class JSLista extends AJSLista {
	
	public void ispisiListu() throws LabisException{
		if(prvi ==null) {
			throw new LabisException("Lista je prazna");
		}
		
		CvorJSListe tekuci = prvi;
		while(tekuci != null) {
			System.out.print(tekuci.podatak + " ");
			tekuci = tekuci.sledeci;
		}
		System.out.println("\n");
	}
	
	public void dodajNaPocetak(int element) {
		CvorJSListe novi = new CvorJSListe(element, prvi);
		prvi = novi;
	}
	
	public void dodajNaKraj(int element) {
		
		if(prvi == null) {
			prvi = new CvorJSListe(element, prvi);
			return;
		}
		
		CvorJSListe tekuci = prvi;
		while(tekuci.sledeci != null)
			tekuci = tekuci.sledeci;
		
		tekuci.sledeci = new CvorJSListe(element, null);
	}
	
	public boolean postojiEL(int element) throws LabisException {
		if(prvi == null)
			throw new LabisException("Lista je prazna");
		CvorJSListe tekuci = prvi;
		while(tekuci != null) {
			if(tekuci.podatak == element) {
				return true;
			}
			tekuci = tekuci.sledeci;
		}
		return false;
	}
	
	public boolean postojiCvor(CvorJSListe cvor) throws LabisException{
		if(prvi == null)
			throw new LabisException("Lista je prazna");
		CvorJSListe tekuci = prvi;
		while(tekuci != null) {
			if(tekuci == cvor)
				return true;
		tekuci = tekuci.sledeci;
		}
		
		return false;
		
	}
	
	public int brojNegativnih() throws LabisException{
		int brojac = 0;
		if(prvi == null)
			throw new LabisException("Greska");
		
		CvorJSListe tekuci = prvi;
		while(tekuci != null) {
			if(tekuci.podatak < 0)
				brojac++;
			tekuci = tekuci.sledeci;
		}
		return brojac;
	}
	
	public int zbirNaParnim() throws LabisException{
		int zbir = 0;
		int brojac = 1;
		if(prvi == null)
			throw new LabisException("Greska");
		
		CvorJSListe tekuci = prvi;
		while(tekuci != null) {
			 if(brojac % 2 == 0) {
				 zbir = zbir + tekuci.podatak;
			 }
			 brojac++;
			 tekuci = tekuci.sledeci;
		}
		return zbir;
	}
	
	public int najveciElement() throws LabisException{
		int max = Integer.MIN_VALUE;
		
		if(prvi == null)
			throw new LabisException("Greska");
		CvorJSListe tekuci = prvi;
		while(tekuci != null) {
			if(tekuci.podatak > max) {
				max = tekuci.podatak;
			}
			tekuci = tekuci.sledeci;
		}
		return max;
	}
	
	public int najmanjiElement() throws LabisException{
		int min = Integer.MAX_VALUE;
		
		if(prvi == null)
			throw new LabisException("Greska");
		
		CvorJSListe tekuci = prvi;
		while(tekuci != null) {
			if(tekuci.podatak < min) {
				min = tekuci.podatak;
			}
			tekuci = tekuci.sledeci;
		}
		return min;
		
	}
	
	public int proizvodPozitivnihDvocifrenihBrojeva() throws LabisException{
		int proizvod = 1;
		if(prvi == null)
			throw new LabisException("Greska");
		
		CvorJSListe tekuci = prvi;
		while(tekuci != null) {
			if(tekuci.podatak >= 10 && tekuci.podatak <= 99) {
				proizvod = proizvod * tekuci.podatak;
			}
			tekuci = tekuci.sledeci;
		}
		
		if(proizvod == 1) {
			throw new LabisException("Ne postoje dvocifreni brojevi u listi");
		}
		
		return proizvod;
	}
	
	public CvorJSListe maxCvor() throws LabisException{
		if(prvi == null)
			throw new LabisException("Greska");
		
		CvorJSListe max = prvi;
		int maxBroj = Integer.MIN_VALUE;
		CvorJSListe tekuci = prvi;
		while(tekuci != null) {
			if(tekuci.podatak > maxBroj) {
				max.podatak = tekuci.podatak;
				max = tekuci;
			}
			tekuci = tekuci.sledeci;
		}
		return max;
	}
	
	public CvorJSListe minCvor() throws LabisException{
		if(prvi == null)
			throw new LabisException("Greska");
		
		CvorJSListe min = prvi;
		int minBroj = Integer.MAX_VALUE;
		CvorJSListe tekuci = prvi;
		while(tekuci != null) {
			if(tekuci.podatak < minBroj) {
				min.podatak = tekuci.podatak;
				min = tekuci;
			}
			tekuci = tekuci.sledeci;
		}
		return min;
	}
	
	public void izbaciPrvi() throws LabisException{
		if(prvi == null)
			throw new LabisException("Greska");
		prvi = prvi.sledeci;
	}
	
	
	public void izbaciSaKraja() throws LabisException{
		if(prvi == null)
			throw new LabisException("Greska");
		
		if(prvi.sledeci == null) {
			prvi = null;
			return;
		}
		CvorJSListe tekuci = prvi;
		while(tekuci.sledeci.sledeci != null) {
			tekuci = tekuci.sledeci;
		}
		tekuci.sledeci = null;
	}
	
	
	public void izbaciCvor(CvorJSListe cvor) throws LabisException{
		if(prvi == null)
			throw new LabisException("Greska");
		if(prvi == cvor) {
			prvi = prvi.sledeci;
			return;
		}
		CvorJSListe tekuci = prvi, prethodni = null;
		while(tekuci.sledeci != null) {
			if(tekuci == cvor) {
				prethodni.sledeci = tekuci.sledeci;
				return;
			}
			prethodni = tekuci;
			tekuci = tekuci.sledeci;
		}
		if(tekuci == cvor) {
			prethodni.sledeci = null;
			return;
		}
		
		throw new LabisException("Uneti cvor se ne nalazi u listi");
	}
	
	public void ubaciNaPoziciju(int element, int pozicija) throws LabisException{
		CvorJSListe cvor = new CvorJSListe(element, null);
		if(pozicija < 0)
			throw new LabisException("Greska");
		if(pozicija > brojElemenata())
			throw new LabisException("Greska");
		if(pozicija == 0) {
			cvor.sledeci = prvi;
			prvi = cvor;
			return;
		}
		
		CvorJSListe tekuci = prvi;
		CvorJSListe prethodni = null;
		for(int i = 0; i < pozicija; i++) {
			prethodni = tekuci;
			tekuci = tekuci.sledeci;
		}
		
		prethodni.sledeci = cvor;
		cvor.sledeci = tekuci;
		
		
		
	}
	
	private int brojElemenata() {//pomocna funkcija za ubaciNaPoziciju
		if(prvi == null)
			return 0;
		
		int brojac = 0;
		
		CvorJSListe tekuci = prvi;
		while(tekuci != null) {
			tekuci = tekuci.sledeci;
			brojac++;
		}
		
		
		return brojac;
	}
	
	public void izbaciSaPozicije(int pozicija) throws LabisException{
		if(pozicija < 0 || pozicija >= brojElemenata())
			throw new LabisException("Greska");
		if(pozicija == 0) {
			prvi = prvi.sledeci;
			return;
		}
		
		CvorJSListe tekuci = prvi;
		
		for(int i = 0; i < brojElemenata() - 1; i++) {
			tekuci = tekuci.sledeci;
		}
		tekuci.sledeci = tekuci.sledeci.sledeci;
	}
	
	
	public void ubaciDuploVeci() throws LabisException {
		if(prvi == null || prvi.sledeci == null)
			throw new LabisException("Greska");
		
		CvorJSListe cvor = new CvorJSListe(prvi.podatak*2, null);
		
		if(prvi.sledeci == null) {
			cvor.sledeci = prvi;
			prvi = cvor;
			return;
		}
		
		CvorJSListe tekuci = prvi, prethodni = null;
		while(tekuci.sledeci != null) {
			prethodni = tekuci;
			tekuci = tekuci.sledeci;
		}
		
	}
	
	public void ubaciPozPosleNeg() throws LabisException {
		if(prvi == null)
			throw new LabisException("Greska");
		CvorJSListe tekuci = prvi;
		
		while(tekuci != null) {
			if(tekuci.podatak < 0) {
				tekuci.sledeci = new CvorJSListe(tekuci.podatak*(-1), tekuci.sledeci);
			}
			tekuci = tekuci.sledeci;
		}

	
	
	}
	
	int brojPojavljivanja(int element) {
		int brojac = 0;
		CvorJSListe tekuci = prvi;
		while(tekuci != null) {
			if(tekuci.podatak == element) {
				brojac++;
			}
		}
		
		return brojac;
	}
	
	public int najcescePonavljanElement() throws LabisException{
		if(prvi == null)
			throw new LabisException("Lista je prazna");
		CvorJSListe tekuci = prvi;
		int max = Integer.MIN_VALUE;
		while(tekuci != null) {
			if(brojPojavljivanja(tekuci.podatak) > max) {
				max = brojPojavljivanja(tekuci.podatak);
			}
		tekuci = tekuci.sledeci;
		}
		
		return max;
	}
	
	public int brojParovaSaSumomK(int k) throws LabisException{
		if(prvi == null || prvi.sledeci == null)
			throw new LabisException("Greska");
		CvorJSListe tekuci = prvi, pomocni = prvi;
		int brojac = 0;
		while(tekuci.sledeci != null) {
			pomocni = tekuci.sledeci;
			while(pomocni != null) {
				if(pomocni.podatak + tekuci.podatak == k) {
					brojac++;
				}
				pomocni = pomocni.sledeci;
			}
			tekuci = tekuci.sledeci;
		}
		return brojac;
	}
	
	public int brojSusednihParovaSaSumomK(int k) throws LabisException{
		if(prvi == null || prvi.sledeci == null)
			throw new LabisException("Greska");
		int brojac = 0;
		CvorJSListe tekuci = prvi;
		while(tekuci.sledeci != null) {
			if(tekuci.podatak + tekuci.sledeci.podatak == k) {
				brojac++;
			}
			tekuci = tekuci.sledeci;
		}
		
		return brojac;
	}
	
	public void ubaciP(int p) throws LabisException{
		if(prvi == null)
			throw new LabisException("Greska");
		
		CvorJSListe tekuci = prvi;
		CvorJSListe noviCvor = new CvorJSListe(p, null);
		
		while(tekuci.sledeci != null) {
			if(tekuci.podatak < p) {
				noviCvor.sledeci = tekuci.sledeci;
				tekuci.sledeci = noviCvor;
				return;
			}
			tekuci = tekuci.sledeci; 
		}
		tekuci.sledeci = noviCvor;
	}

	
	
	void dodajCvorNaPocetak(CvorJSListe cvor) {
		cvor.sledeci = prvi;
		prvi = cvor;
	}
	
	public void invertujListuBezPomocneListe() throws LabisException {
		if(prvi == null)
			throw new LabisException("Lista je prazna");
		
		CvorJSListe tekuci = prvi, pom;
		while(tekuci != null) {
			pom = tekuci;
			tekuci = tekuci.sledeci;
			izbaciCvor(pom);
			dodajCvorNaPocetak(pom);
			
		}
	}
	
	public int zbirNajvecaTri() throws LabisException {
		if(prvi == null || prvi.sledeci == null || prvi.sledeci.sledeci == null)
			throw new LabisException("Greska");
		CvorJSListe tekuci = prvi;
		int e1=Integer.MIN_VALUE,e2=Integer.MIN_VALUE,e3=Integer.MIN_VALUE;
		
		while(tekuci != null) {
			if(tekuci.podatak >= e1) {
				e3=e2;
				e2=e1;
				e1=tekuci.podatak;
			}else if (tekuci.podatak >= e2) {
				e3 = e2;
				e2 = tekuci.podatak;
			}else if (tekuci.podatak >= e3) {
				e3 = tekuci.podatak;
			}
		}
		
		return e1+e2+e3;
	}
	
	
	
	
	
	
}
