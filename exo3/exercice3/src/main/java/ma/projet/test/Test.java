package ma.projet.test;

import ma.projet.beans.Femme;
import ma.projet.beans.Homme;
import ma.projet.beans.Mariage;
import ma.projet.services.FemmeService;
import ma.projet.services.HommeService;
import ma.projet.services.MariageService;

import java.text.SimpleDateFormat;
import java.util.List;

public class Test {

    public static void main(String[] args) throws Exception {

        FemmeService fs = new FemmeService();
        HommeService hs = new HommeService();
        MariageService ms = new MariageService();

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");


        //  Création des femmes (10)


        Femme f1 = new Femme("HAJAR", "RIAHI", "0623451111", "El Jadida", sdf.parse("13/02/1986"));
        Femme f2 = new Femme("IMANE", "MAROUANI", "0658742222", "Khouribga", sdf.parse("22/05/1988"));
        Femme f3 = new Femme("WAFAA", "MORDI", "0639183844", "Essaouira", sdf.parse("12/07/1990"));
        Femme f4 = new Femme("KHADIJA", "SLAMI", "0641234444", "Meknes", sdf.parse("01/01/1970"));
        Femme f5 = new Femme("SABRINA", "IDAOUDI", "0657411155", "Nador", sdf.parse("15/09/1991"));
        Femme f6 = new Femme("HINED", "MIHFAD", "0668528888", "Beni Mellal", sdf.parse("11/01/1988"));
        Femme f7 = new Femme("IMANE", "EL KHALFI", "0679637777", "Laayoune", sdf.parse("05/04/1991"));
        Femme f8 = new Femme("HIND", "BENALI", "0687418888", "Dakhla", sdf.parse("17/11/1989"));
        Femme f9 = new Femme("FATIMA", "DABIBI", "0698529999", "Ouarzazate", sdf.parse("30/06/1986"));
        Femme f10 = new Femme("HAJAR", "LEGHRIB", "0601471233", "Taroudant", sdf.parse("25/12/1994"));

        fs.create(f1); fs.create(f2); fs.create(f3); fs.create(f4); fs.create(f5);
        fs.create(f6); fs.create(f7); fs.create(f8); fs.create(f9); fs.create(f10);


        //  Création des hommes (5)


        Homme h1 = new Homme("OMAR", "ARFAOUI", "0703211116", "El Jadida", sdf.parse("01/01/1975"));
        Homme h2 = new Homme("AMIN", "MANSOURI", "0708922222", "Khouribga", sdf.parse("12/04/1980"));
        Homme h3 = new Homme("ILYAS", "CHAKIR", "0709833333", "Meknes", sdf.parse("03/08/1978"));
        Homme h4 = new Homme("MAROUANE", "ADILI", "0704441744", "Essaouira", sdf.parse("17/03/1982"));
        Homme h5 = new Homme("HICHAME", "MOUMNI", "0705599555", "Nador", sdf.parse("25/08/1979"));

        hs.create(h1); hs.create(h2); hs.create(h3); hs.create(h4); hs.create(h5);


        //  Mariages pour OMAR ARFAOUI


        // Mariages en cours
        ms.create(new Mariage(sdf.parse("03/09/1990"), null, 4, h1, f1));
        ms.create(new Mariage(sdf.parse("03/09/1995"), null, 2, h1, f2));
        ms.create(new Mariage(sdf.parse("04/11/2000"), null, 3, h1, f3));

        // Mariage échoué
        ms.create(new Mariage(sdf.parse("03/09/1989"), sdf.parse("03/09/1990"), 0, h1, f4));


        // LISTE DES FEMMES


        System.out.println("\n===== LISTE DES FEMMES =====");
        fs.findAll().forEach(System.out::println);


        // FEMME LA PLUS ÂGÉE


        System.out.println("\n===== FEMME LA PLUS ÂGÉE =====");
        System.out.println(fs.femmePlusAgee());


        //  ÉPOUSES ENTRE DEUX DATES


        System.out.println("\n===== ÉPOUSES ENTRE 1988 ET 2001 =====");
        hs.findEpousesBetweenDates(
                h1.getId(),
                sdf.parse("01/01/1988"),
                sdf.parse("01/01/2001")
        ).forEach(System.out::println);


        //  NOMBRE D’ENFANTS


        System.out.println("\n===== NOMBRE D'ENFANTS DE HAJAR RIAHI =====");
        System.out.println(
                fs.countEnfantsBetweenDates(
                        f1.getId(),
                        sdf.parse("01/01/1988"),
                        sdf.parse("01/01/2025")
                )
        );


        // FEMMES MARIÉES ≥ 2 FOIS


        System.out.println("\n===== FEMMES MARIÉES AU MOINS 2 FOIS =====");
        fs.femmesMarieesDeuxFois().forEach(System.out::println);


        // HOMMES MARIÉS À 4 FEMMES


        System.out.println("\n===== HOMMES MARIÉS À 4 FEMMES =====");
        System.out.println(
                fs.hommesAvecQuatreFemmes(
                        sdf.parse("01/01/1988"),
                        sdf.parse("01/01/2025")
                )
        );


        // DÉTAILS COMPLETS DES MARIAGES


        System.out.println("\n===== DÉTAILS DES MARIAGES =====");
        afficherMariagesComplet(h1.getId(), ms, sdf);
    }

    private static void afficherMariagesComplet(int hommeId, MariageService ms, SimpleDateFormat sdf) {

        List<Mariage> mariages = ms.findByHomme(hommeId);

        System.out.println("Nom : OMAR ARFAOUI");

        System.out.println("Mariages En Cours :");
        int i = 1;
        for (Mariage m : mariages) {
            if (m.getDateFin() == null) {
                System.out.printf("%d. Femme : %-12s %-12s Date Début : %s    Nbr Enfants : %d%n",
                        i++, m.getFemme().getNom(), m.getFemme().getPrenom(),
                        sdf.format(m.getDateDebut()), m.getNbrEnfant());
            }
        }

        System.out.println("\nMariages échoués :");
        i = 1;
        for (Mariage m : mariages) {
            if (m.getDateFin() != null) {
                System.out.printf("%d. Femme : %-12s %-12s Date Début : %s    Date Fin : %s    Nbr Enfants : %d%n",
                        i++, m.getFemme().getNom(), m.getFemme().getPrenom(),
                        sdf.format(m.getDateDebut()), sdf.format(m.getDateFin()), m.getNbrEnfant());
            }
        }
    }
}