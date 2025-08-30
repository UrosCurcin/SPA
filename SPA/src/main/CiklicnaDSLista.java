package main;

import labis.cvorovi.CvorDSListe;
import labis.exception.LabisException;
import labis.liste.ADSLista;

public class CiklicnaDSLista extends ADSLista {
	public void dodajNaKraj(int p) {
		if(prvi == null) {
			CvorDSListe novi = new CvorDSListe(p,null,null);
			prvi = novi;
			novi.sledeci = novi;
			novi.prethodni = novi;
			return;
		}
		
		CvorDSListe tekuci = prvi.prethodni;
		
		CvorDSListe novi = new CvorDSListe(p, tekuci, prvi);
		tekuci.sledeci = novi;
		prvi.prethodni = novi;
		
	}
	
	
	public void dodajNaPocetak(int p) {
		if(prvi == null) {
			CvorDSListe novi = new CvorDSListe(p,null,null);
			prvi = novi;
			novi.sledeci = novi;
			novi.prethodni = novi;
			return;
		}
		
		CvorDSListe novi = new CvorDSListe(p, prvi.prethodni, prvi);
		prvi.prethodni.sledeci = novi;
		prvi.prethodni = novi;
		prvi = novi;
	}
	
	public void izbaciCvor(CvorDSListe cvor) throws LabisException{
		if(prvi == null)
			throw new LabisException("Greska");
		
		if(prvi == cvor && prvi.sledeci == prvi) {
			prvi=null;
			return;
		}
		
		if(prvi == cvor) {
			prvi.prethodni.sledeci = prvi.sledeci;
			prvi.sledeci.prethodni = prvi.prethodni;
			prvi = prvi.sledeci;
			return;
		}
		
		CvorDSListe tekuci = prvi;
		do {
			if(tekuci == cvor) {
				tekuci.sledeci.prethodni = tekuci.prethodni;
				tekuci.prethodni.sledeci = tekuci.sledeci;
				return;
			}
			tekuci = tekuci.sledeci;
		}while(tekuci != prvi);
		
		throw new LabisException("Greska");
		
	}
	
}
