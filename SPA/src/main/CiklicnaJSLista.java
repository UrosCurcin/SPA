package main;

import labis.cvorovi.CvorJSListe;
import labis.exception.LabisException;
import labis.liste.AJSLista;

public class CiklicnaJSLista extends AJSLista{
	public void ispisi() throws LabisException{
		if(prvi == null)
			throw new LabisException("Greska");
		CvorJSListe tekuci = prvi;
		do {
			System.out.print(tekuci.podatak + " ");
			tekuci = tekuci.sledeci;
		}while(tekuci != prvi);
	}
	
	
	public void dodajNaKraj(int element) throws LabisException{
		CvorJSListe noviCvor = new CvorJSListe(element, null);
		if(prvi == null) {
			prvi = noviCvor;
			noviCvor.sledeci = prvi;
			return;
		}
		
		CvorJSListe tekuci = prvi;
		do {
			tekuci = tekuci.sledeci;
		}while(tekuci.sledeci != prvi);
		tekuci.sledeci = noviCvor;
		noviCvor.sledeci = prvi;
		
	}
	
	
	public void dodajNaPocetak(int element) {
		CvorJSListe noviCvor = new CvorJSListe(element, null);
		if(prvi == null) {
			prvi = noviCvor;
			noviCvor.sledeci = prvi;
			return;
		}
		CvorJSListe tekuci = prvi;
		do {
			tekuci = tekuci.sledeci;
		}while(tekuci.sledeci != prvi);
		
		noviCvor.sledeci = prvi;
		tekuci.sledeci = noviCvor;
	}
	
	
	public void ubaciIzmedju2Neg(int broj) throws LabisException{
		if(prvi == null) {
			throw new LabisException("Greska");
		}
		CvorJSListe tekuci = prvi;
		do {
			if(tekuci.podatak < 0 && tekuci.sledeci.podatak < 0) {
				CvorJSListe novi = new CvorJSListe(broj, tekuci.sledeci);
				tekuci.sledeci = novi;
			}
		}while(tekuci != prvi);
	}
	
	public int brojElemenata() {
		if(prvi == null)
			return 0;
		int brojac = 0;
		CvorJSListe tekuci = prvi;
		do {
			brojac++;
			tekuci = tekuci.sledeci;
		}while(tekuci != prvi);
		return brojac;
	}
	
	public int brojElemenata(CiklicnaJSLista l1, CiklicnaJSLista l2) {
		return l1.brojElemenata() - l2.brojElemenata();
	}
	
	public int brojElemenata(CvorJSListe prvi) {
		if(prvi == null)
			return 0;
		
		int brojac = 0;
		CvorJSListe tekuci = prvi;
		do {
			brojac++;
			tekuci = tekuci.sledeci;
		}while(tekuci != prvi);
		
		return brojac;
	}
	
	
	
	public int uporediDveListe(CvorJSListe prvi1, CvorJSListe prvi2) {
		return brojElemenata(prvi1) - brojElemenata(prvi2);
	}
	
	
	public void izbaciCvor(CvorJSListe cvor) throws LabisException{
		
		if(prvi == null) {
			throw new LabisException("Greska");
		}
		
		if(prvi == cvor && prvi.sledeci == prvi) {
			prvi = null; 
			return;
		}
		
		CvorJSListe tekuci = prvi;
		
		do {
			tekuci = tekuci.sledeci;
		}while(tekuci.sledeci != prvi);
		
		if(prvi == cvor) {
			prvi = prvi.sledeci;
			tekuci.sledeci = prvi;
			return;
		}
		
		tekuci = prvi;
		CvorJSListe prethodni = prvi;
		
		do {
			if(tekuci == cvor) {
				prethodni.sledeci = tekuci.sledeci;
				return;
			}
			prethodni = tekuci;
			tekuci = tekuci.sledeci;
		}while(tekuci.sledeci != prvi);
		
		if(tekuci == cvor) {
			prethodni.sledeci = prvi;
			return;
		}
		
		throw new LabisException("Greska");

	}
	
	
	public int drugiNajveciElementSortirana() throws LabisException {
		if(prvi == null || prvi.sledeci == prvi)
			throw new LabisException("Greska");
		
		if(prvi.sledeci.sledeci == prvi)
			return prvi.podatak;
		
		CvorJSListe tekuci = prvi;
		do {
			tekuci = tekuci.sledeci;
		}while(tekuci.sledeci.sledeci != prvi);
		
		
		return tekuci.podatak;
		
	}
	
	public int drugiNajveciElementNeSortirana() throws LabisException{
		if(prvi == null || prvi.sledeci == prvi)
			throw new LabisException("Greska");
		
		CvorJSListe tekuci = prvi;
		int max1 = Integer.MIN_VALUE;
		int max2 = Integer.MIN_VALUE;
		
		do {
			if(tekuci.podatak > max1) {
				max2 = max1;
				max1 = tekuci.podatak;
			}else if(tekuci.podatak > max2) {
				max2 = tekuci.podatak;
			}
			
			tekuci = tekuci.sledeci;
		}while(tekuci.sledeci != prvi);
		
		return max2;
	}
	
	
	
	
	
	
}
