package main;

import labis.exception.LabisException;
import labis.generator.StabloGenerator;

public class Test {

	public static void main(String[] args) throws LabisException {
		BinarnoStablo stablo = new BinarnoStablo();
		StabloGenerator.izgenerisiStablo(stablo);
		//StabloGenerator.zameniVrednost(stablo.koren, 217, 0);
		
		stablo.infiksOriginal();
		//System.out.println(stablo.brElGlavna());
		//System.out.println(stablo.postoji(stablo.koren.levo.desno));
		
		//System.out.println(stablo.brojElemenataUIntervalu(1, 100));
		System.out.println(stablo.brojNeparnihListova());
		
	}
}
