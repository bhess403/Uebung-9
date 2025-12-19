package h1;

import java.util.ArrayList;

public class H1_main {
        public static void main(String[] args) {
            PrioListe meineListe = new PrioListe();

            Patient A = new Patient("Nils", 1);
            Patient B = new Patient("Tom", 10);
            Patient C = new Patient("Franz", 5);
            Patient D = new Patient("Gerd", 7);


            meineListe.addPatient(B);
            meineListe.addPatient(C);
            meineListe.addPatient(A);
            meineListe.addPatient(D);

            System.out.println(meineListe.toString());

            System.out.println(meineListe.getPosition(D));
        }

}
