package main;

import labis.cvorovi.CvorStabla;
import labis.exception.LabisException;
import labis.stabla.ABinarnoStablo;

public class BinarnoStablo extends ABinarnoStablo {
	
	public void infiks(CvorStabla koren) {//LKD pretrazivanje, uvek se kao rezultat dobija sortiran niz
		if(koren == null)
			return;
		infiks(koren.levo);
		System.out.print(koren.podatak + " ");
		infiks(koren.desno);
	}
	
	public void infiksOriginal() throws LabisException {
		if(koren == null)
			throw new LabisException("Greska");
		infiks(koren);
		System.out.println("\n");
		
	}
	
	public int brElGlavna() throws LabisException{
		if(koren == null)
			throw new LabisException("Greska");
		return brojElemenataStabla(koren);
	}
	
	
	public int brojElemenataStabla(CvorStabla koren) {
		if(koren == null)
			return 0;
		return 1 + brojElemenataStabla(koren.levo) + brojElemenataStabla(koren.desno);
		
	}
	
	public int prNepGlavna() throws LabisException{
		if(koren == null)
			throw new LabisException("Greska");
		System.out.println("\n");
		return proizvodNeparnih(koren);
		
	}
	
	public int proizvodNeparnih(CvorStabla koren) {
		if(koren == null)
			return 1;
		if(koren.podatak % 2 == 1) {
			return koren.podatak * proizvodNeparnih(koren.levo) * proizvodNeparnih(koren.desno);
		}
		return proizvodNeparnih(koren.levo) * proizvodNeparnih(koren.desno);
	}
	
	public int brojCvorovaLevoDete() throws LabisException{
		if(koren == null)
			throw new LabisException("Greska");
		return brojCvorovaLevoDetePom(koren);
	}
	
	
	public int brojCvorovaLevoDetePom(CvorStabla koren) {
		if(koren == null)
			return 0;
		if(koren.levo != null) {
			return 1 + brojCvorovaLevoDetePom(koren.levo) + brojCvorovaLevoDetePom(koren.desno);
		}
		return brojCvorovaLevoDetePom(koren.levo) + brojCvorovaLevoDetePom(koren.desno);
	}
	
	public boolean postoji(CvorStabla cvor) throws LabisException {
		if(koren == null)
			throw new LabisException("Greska");
		if(cvor == null)
			throw new LabisException("Greska");
		
		return postojiPom(cvor, koren);
	}
	
	public boolean postojiPom(CvorStabla cvor, CvorStabla koren) {
		if(koren == null)
			return false;
		if(koren == cvor)
			return true;
		
		return postojiPom(cvor, koren.levo) || postojiPom(cvor, koren.desno);
	}
	
	public int brojElemenataUIntervalu(int dg, int gg) throws LabisException{
		if(koren == null)
			throw new LabisException("Greska");
		if(dg >= gg)
			throw new LabisException("Greska");
		return brojElUIntervaluPom(dg, gg, koren);
	}
	
	
	public int brojElUIntervaluPom(int dg, int gg, CvorStabla koren) {
		if(koren == null)
			return 0;
		if(koren.podatak > dg && koren.podatak < gg)	
			return 1 + brojElUIntervaluPom( dg, gg, koren.levo) + brojElUIntervaluPom(dg, gg, koren.desno);
	
		return brojElUIntervaluPom(dg, gg, koren.levo) + brojElUIntervaluPom(dg, gg, koren.desno);
	
	}
	
	public int brojNeparnihListova() throws LabisException{
		if(koren == null)
			throw new LabisException("Greska");
		
		return brojNeparnihListovaPom(koren);
	}
	
	public int brojNeparnihListovaPom(CvorStabla koren) {
		if(koren == null)
			return 0;
		
		if(koren.levo == null && koren.desno == null && koren.podatak % 2 == 1) {
			return 1 + brojNeparnihListovaPom(koren.levo) + brojNeparnihListovaPom(koren.desno);
		}
		
		return brojNeparnihListovaPom(koren.levo) + brojNeparnihListovaPom(koren.desno);
	}
	
	public int zbirJednocifrenihPolulistova() throws LabisException{
		if(koren == null)
			throw new LabisException("Greska");
		
		return zbirJednocifrenihPolulistovaPom(koren);
	}
	
	
	public int zbirJednocifrenihPolulistovaPom(CvorStabla koren) {
		if(koren == null)
			return 0;
		if((koren.desno == null) != (koren.levo == null) && (koren.podatak >= 0 && koren.podatak <= 9)) {
			return koren.podatak + zbirJednocifrenihPolulistovaPom(koren.levo) + zbirJednocifrenihPolulistovaPom(koren.desno);
		}
		return zbirJednocifrenihPolulistovaPom(koren.levo) + zbirJednocifrenihPolulistovaPom(koren.desno);
	}
	
	public int brojElSaManjimDetetom() throws LabisException {
		if(koren == null)
			throw new LabisException("Greska");
		
		return brojElSaManjimDetetomPom(koren);
	}
	
	public int brojElSaManjimDetetomPom(CvorStabla koren) {
		if(koren == null || koren.levo == null || koren.desno == null)
			return 0;
		if(koren.levo == null && koren.desno == null)
			return 0;
			
		if(koren.levo == null) {
			if(koren.desno.podatak <= koren.podatak) {
				return 1 + brojElSaManjimDetetomPom(koren.levo) + brojElSaManjimDetetomPom(koren.desno);
			}
		}
		if(koren.desno == null) {
			if(koren.levo.podatak <= koren.podatak) {
				return 1 + brojElSaManjimDetetomPom(koren.levo) + brojElSaManjimDetetomPom(koren.desno);
			}
		}
		
		if(koren.levo.podatak < koren.podatak && koren.desno.podatak < koren.podatak) {
			return 1 + brojElSaManjimDetetomPom(koren.levo) + brojElSaManjimDetetomPom(koren.desno);
		}
		
		return brojElSaManjimDetetomPom(koren.levo) + brojElSaManjimDetetomPom(koren.desno);
	}
	
	
	public int max(CvorStabla koren) {
		if(koren == null)
			return Integer.MIN_VALUE;
		return Math.max(koren.podatak, Math.max(max(koren.levo), max(koren.desno)));
	}
	
	
	public int visinaPom(CvorStabla koren) {
		if(koren == null)
			return 0;
		if(koren.levo == null && koren.desno == null)
			return 1;
		return 1 + Math.max(visinaPom(koren.levo), visinaPom(koren.desno));
	}
	
	public int visina() throws LabisException{
		if(koren == null)
			throw new LabisException("Greska");
		return visinaPom(koren);
	}
	
	
	public int brojElemenataUIntervalu(CvorStabla koren, int dg, int gg) {
		if(koren == null)
			return 0;
		if(koren.podatak > dg && koren.podatak < gg)
			return 1 + brojElemenataUIntervalu(koren.levo, dg, gg) + brojElemenataUIntervalu(koren.desno, dg, gg);
		
		return brojElemenataUIntervalu(koren.levo, dg, gg) + brojElemenataUIntervalu(koren.desno, dg, gg);
		
	}
	
	public int brojElemenataUIntervaluOriginal(int dg, int gg) throws LabisException{
		if(koren == null)
			throw new LabisException("Greska");
		
		return brojElemenataUIntervalu(koren, dg, gg);
	}
	
	public int visina(CvorStabla koren) {
		if(koren == null)
			return 0;
		
		if(koren.levo == null && koren.desno == null)
			return 1;
		
		return 1 + Math.max(visina(koren.levo), visina(koren.desno));
	}
	
	
	public int zbirListovaNaNivou(CvorStabla koren, int nivo, int trazeniNivo) {
		if(koren == null)
			return 0;
		if(koren.levo == null && koren.desno == null && trazeniNivo == nivo) {
			return koren.podatak + zbirListovaNaNivou(koren.levo, nivo + 1, trazeniNivo) +
					zbirListovaNaNivou(koren.desno, nivo + 1, trazeniNivo);
		}
		
		return zbirListovaNaNivou(koren.levo, nivo + 1, trazeniNivo) + 
				zbirListovaNaNivou(koren.desno, nivo + 1, trazeniNivo);
	}
	
	public int zbirListovaNaNivouOriginal() throws LabisException{
		if(koren == null)
			throw new LabisException("Greska");
		int najdubljiNivo = visina(koren);
		
		
		return zbirListovaNaNivou(koren, 1, najdubljiNivo);
	}
	
	public boolean postoji(CvorStabla koren, CvorStabla element) {
		if(koren == null)
			return false;
		else if(koren== element) {
			return true;
		}
		
		return postoji(koren.levo, element) || postoji(koren.desno, element);
		
	}
	
	public int proizvodZajednickihPredaka(CvorStabla koren, CvorStabla cvor1, CvorStabla cvor2) {
		if(koren == null)
			return 1;
		if(postoji(koren.levo, cvor1) || postoji(koren.desno, cvor1) && (postoji(koren.levo, cvor2) || postoji(koren.desno, cvor2))) {
			return koren.podatak * proizvodZajednickihPredaka(koren.levo, cvor1, cvor2) * 
					proizvodZajednickihPredaka(koren.desno, cvor1, cvor2);
		}
		
		return proizvodZajednickihPredaka(koren.levo, cvor1, cvor2) * 
				proizvodZajednickihPredaka(koren.desno, cvor1, cvor2);
	}
	
	public int prizvodZajednickihPredakaOriginal(CvorStabla cvor1, CvorStabla cvor2) throws LabisException{
		if(koren == null || cvor1 == null || cvor2 == null)
			throw new LabisException("Greska1");
		if(proizvodZajednickihPredaka(koren, cvor1, cvor2) == 1)
			throw new LabisException("Greska2");
		if(!postoji(koren, cvor1) || !postoji(koren,cvor2)) {
			throw new LabisException("Greska3");
		}
		if(cvor1 == koren || cvor2 == koren)
			throw new LabisException("Greska4");
		
		
		return proizvodZajednickihPredaka(koren, cvor1, cvor2);
	}
	
	
	public int zbirPozitivnih(CvorStabla koren) {
		if(koren == null)
			return 0;
		
		if(koren.podatak > 0)
			return koren.podatak + zbirPozitivnih(koren.levo) + zbirPozitivnih(koren.desno);
		
		return zbirPozitivnih(koren.levo) + zbirPozitivnih(koren.desno);
	}
	
	public int razlikaNegativnih(CvorStabla koren) {
		if(koren == null)
			return 0;
		if(koren.podatak < 0)
			return koren.podatak - razlikaNegativnih(koren.levo) - razlikaNegativnih(koren.desno);
		
		return razlikaNegativnih(koren.levo) - razlikaNegativnih(koren.desno);
	}
	
	public int zbirPOZNEG() throws LabisException{
		if(koren == null)
			throw new LabisException("Greska");
		
		return (int)zbirPozitivnih(koren) + Math.abs(razlikaNegativnih(koren));
	}
	
	
	public int najveciZbirKL(CvorStabla koren) {
		if(koren == null)
			return 0;
		
		if(koren.levo == null && koren.desno == null) 
			return koren.podatak;
		
		if(koren.levo == null)
			return koren.podatak + najveciZbirKL(koren.desno);
		
		if(koren.desno == null)
			return koren.podatak + najveciZbirKL(koren.levo);
		
		return koren.podatak + Math.max(najveciZbirKL(koren.levo), najveciZbirKL(koren.desno));
	}
	
	public int najveciZbirKorenList() throws LabisException{
		if(koren == null)
			throw new LabisException("Greska");
		
		return najveciZbirKL(koren);
	}
	
	
	public int prosekElemenataLevoDeteVeceDesno(CvorStabla koren) {
		if(koren == null)
			return 0;
		
		if(koren.levo != null && koren.desno != null && koren.levo.podatak > koren.desno.podatak) {
			return koren.podatak + prosekElemenataLevoDeteVeceDesno(koren.levo) + prosekElemenataLevoDeteVeceDesno(koren.desno);
		}
		
		if(koren.levo != null && koren.desno == null)
			return koren.podatak + prosekElemenataLevoDeteVeceDesno(koren.levo) + prosekElemenataLevoDeteVeceDesno(koren.desno);
	
		return prosekElemenataLevoDeteVeceDesno(koren.levo) + prosekElemenataLevoDeteVeceDesno(koren.desno);
	
	
	}
	
	public int brojElemenataLevoDeteVeceDesno(CvorStabla koren) {
		if(koren == null)
			return 0;
		
		if(koren.levo != null && koren.desno != null && koren.levo.podatak > koren.desno.podatak)
			return 1 + brojElemenataLevoDeteVeceDesno(koren.levo) + brojElemenataLevoDeteVeceDesno(koren.desno);
	
		if(koren.levo != null && koren.desno == null)
			return 1 + brojElemenataLevoDeteVeceDesno(koren.levo) + brojElemenataLevoDeteVeceDesno(koren.desno);
	
		
		return brojElemenataLevoDeteVeceDesno(koren.levo) + brojElemenataLevoDeteVeceDesno(koren.desno);
		
	}
	
	public int prosekElemenataLevoDeteVeceDesnoOriginal() throws LabisException{
		if(koren == null)
			throw new LabisException("Greska");
		
		return prosekElemenataLevoDeteVeceDesno(koren)/brojElemenataLevoDeteVeceDesno(koren);
	}
	
}
