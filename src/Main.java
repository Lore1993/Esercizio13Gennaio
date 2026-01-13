import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

//Es.1
        System.out.println("Dammi il numero di persone che vuoi inserire in lista");
        int insiemeN = scanner.nextInt();
        Set<String> parole = new HashSet<>();
        for (int i = 0; i < insiemeN; i++) {
            System.out.println("Scrivi i nomi di chi partecipa alla lista");
            String parola = String.valueOf(scanner.next());
            parole.add(parola);
            parola = "";
        }
        System.out.println("Lista partecipanti:");
        System.out.println(parole);

        //Es2
        System.out.println("Dammi un numero N (da 0 a 100)");
        int numeroN = scanner.nextInt();
        List<Integer> numeri = new ArrayList<>();
        Random random = new Random();
        for (int i = 0; i < numeroN; i++) {
            int casuale = random.nextInt(101);
            numeri.add(casuale);


        }
        System.out.println("N numeri casuali:");
        System.out.println(numeri);

        //Es2.1
        List<Integer> numeriAvantiAndre = new ArrayList<>(numeri);

        for (int i = numeriAvantiAndre.size() - 1; i >= 0; i--) {
            numeriAvantiAndre.add(numeriAvantiAndre.get(i));

        }
        System.out.println("N numeri casuali avanti e indietro");
        System.out.println(numeriAvantiAndre);


        //Es2.2
        List<Integer> pariDispari = new ArrayList<>(numeri);

        if (numeri.size() > 10) {
            for (int i = 0; i < pariDispari.size(); i++) {
                if (pariDispari.get(i) % 2 == 0) {
                    System.out.println(pariDispari.get(i));
                }
            }
        } else {
            for (int i = 0; i < pariDispari.size(); i++) {
                if (pariDispari.get(i) % 2 != 0) {
                    System.out.println(pariDispari.get(i));
                }
            }
        }


        //Es.3


    }
}
