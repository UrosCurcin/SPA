package main;

import labis.cvorovi.CvorDSListe;
import labis.exception.LabisException;
import labis.liste.ADSLista;

public class DSLista extends ADSLista{
	
	public void ispisiListu() throws LabisException{
		if(prvi == null)
			throw new LabisException("Lista je prazna");
		
		CvorDSListe tekuci = prvi;
		while(tekuci != null) {
			System.out.print(tekuci.podatak + " ");
			tekuci = tekuci.sledeci;
		}
		
		System.out.println();
	}
	
	public void ispisiListuUNazad() throws LabisException{
		if(prvi == null)
			throw new LabisException("Lista je prazna");
		
		CvorDSListe tekuci = prvi;
		while(tekuci.sledeci != null)
			tekuci = tekuci.sledeci;
		
		while(tekuci != null) {
			System.out.print(tekuci.podatak + " ");
			tekuci = tekuci.prethodni;
		}
		System.out.println();
	}
	
	public void dodajNaPocetak(int element) {
		if(prvi == null) {
			prvi = new CvorDSListe(element,null, null);
			return;
		}
		CvorDSListe novi = new CvorDSListe(element, null, prvi);
		prvi.prethodni = novi;
		prvi = novi;
	}
	
	
	public void dodajNaKraj(int element) {
		if(prvi == null) {
			prvi = new CvorDSListe(element,null,null);
			return;
		}
		CvorDSListe tekuci = prvi;
		while(tekuci.sledeci != null)
			tekuci = tekuci.sledeci;
		
		tekuci.sledeci = new CvorDSListe(element, tekuci, null);
		
	}
	
	@Override
	public void popuniListu() throws LabisException {
		if(prvi == null || prvi.sledeci == null)
			throw new LabisException("Greska");
		CvorDSListe tekuci = prvi;
		while(tekuci.sledeci != null) {
			if(tekuci.podatak - tekuci.sledeci.podatak != -1) {
				CvorDSListe novi = new CvorDSListe(tekuci.podatak + 1, tekuci, tekuci.sledeci);
				tekuci.sledeci.prethodni = novi;
				tekuci.sledeci = novi;
			}
			
			tekuci = tekuci.sledeci;
		}
		
		
	}
	
	public void izbaciCvor(CvorDSListe cvor) throws LabisException {
		if(prvi.sledeci == null && prvi == cvor) {
			prvi = null;
			return;
		}
		if(prvi == cvor) {
			prvi = prvi.sledeci;
			prvi.prethodni = null;
			return;
		}
		
		CvorDSListe tekuci = prvi;
		while(tekuci.sledeci != null) {
			if(tekuci == cvor) {
				tekuci.prethodni.sledeci = tekuci.sledeci;
				tekuci.sledeci.prethodni = tekuci.prethodni;
				return;
			}
			tekuci = tekuci.sledeci;
		}
		if(tekuci == cvor) {
			tekuci.prethodni.sledeci = null;
			return;
		}
		throw new LabisException("Greska");
		
		
	}
	
	public void dodajNaPreposlednje(int element) throws LabisException{
		if(prvi == null)
			throw new LabisException("Greska");
		if(prvi.sledeci == null) {
			CvorDSListe novi = new CvorDSListe(element, null, prvi);
			prvi.prethodni = novi;
			prvi = novi;
			return;
		}
		
		CvorDSListe tekuci = prvi;
		
		while(tekuci.sledeci.sledeci != null) {
			tekuci = tekuci.sledeci;
		}
		CvorDSListe novi = new CvorDSListe(element, tekuci, tekuci.sledeci);
		tekuci.sledeci.prethodni = novi;
		tekuci.sledeci = novi;
	}
 	
	
	public boolean daLiPostoji(CvorDSListe cvor, CvorDSListe prvi) throws LabisException{
		if(prvi == null)
			throw new LabisException("Greska");
		
		CvorDSListe tekuci = prvi;
		while(tekuci != null) {
			if(tekuci == cvor) {
				return true;
			}
			tekuci = tekuci.sledeci;
		}
		return false;
	}
	
	public CvorDSListe vratiCvorUKomSeSpajaju(CvorDSListe prvi1, CvorDSListe prvi2) throws LabisException{
		if(prvi1 == null || prvi2 == null)
			throw new LabisException("Greska");
		
		
		CvorDSListe tekuci1 = prvi1;
		while(tekuci1 != null) {
			if(daLiPostoji(tekuci1, prvi2))
				return tekuci1;
			
			tekuci1 = tekuci1.sledeci;
		}
		
		return null;
	}
	
	
	public int brojElemenata(CvorDSListe prvi) {
		int brojac = 0;
		CvorDSListe tekuci = prvi;
		while(tekuci != null) {
			brojac++;
			tekuci = tekuci.sledeci;
		}
		return brojac;
	}
	
	public int listaUBroj(CvorDSListe prvi) {
		int koeficijent = (int) Math.pow(10, brojElemenata(prvi) - 1);
		int broj = 0;
		CvorDSListe tekuci = prvi;
		while(tekuci != null) {
			broj += tekuci.podatak*koeficijent;
			tekuci = tekuci.sledeci;
			koeficijent /= 10;
		}
		return broj;
	}
	
	
	public CvorDSListe vratiListuKaoZbirElemenataDveListe(CvorDSListe prvi1, CvorDSListe prvi2) throws LabisException{
		if(prvi1 == null || prvi2 == null)
			throw new LabisException("Greska");
		
		int broj1 = listaUBroj(prvi1);
		int broj2 = listaUBroj(prvi2);
		int zbir = broj1 + broj2;
		
		DSLista lista = new DSLista();
		while(zbir > 0) {
			int j = zbir%10;
			lista.dodajNaPocetak(j);
			zbir /= 10;
		}
		
		
		
		return lista.prvi;
	}
	
	
	
}

