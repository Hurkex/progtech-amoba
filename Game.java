package hu.progtech.amoba;

import java.util.Random;
import java.util.Scanner;

public class Game {
    private final Board b = new Board();
    private final HighScoreDao dao = new HighScoreDao();
    private final Random rnd = new Random();

    public void run() {
        Scanner sc = new Scanner(System.in);

        while (!b.hasWinner()) {
            b.print();
            System.out.print("Lépés (pl. b3): ");
            String s = sc.nextLine().trim().toLowerCase();
            int c = s.charAt(0)-'a';
            int r = Integer.parseInt(s.substring(1))-1;

            if (!b.canPlace(r,c)) {
                System.out.println("Nem tehető oda.");
                continue;
            }

            b.place(r,c,'x');
            if (b.hasWinner()) break;

            // simple AI
            while (true) {
                int rr=rnd.nextInt(10), cc=rnd.nextInt(10);
                if (b.canPlace(rr,cc)) {
                    b.place(rr,cc,'o');
                    break;
                }
            }
        }

        b.print();
        System.out.println("Győztes: "+b.getWinner());
        if (b.getWinner()=='x') dao.addWin("Játékos");
    }
}
