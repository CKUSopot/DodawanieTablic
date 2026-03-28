import java.util.Scanner;

public class DodawanieTablic {
    public static void main(String[] args) {
        int[][] tab1 = {
                {1,3,4},
                {3,5,2}
        };
        int[][] tab2 = {
                {4,2,1},
                {6,3,5}
        };

        final int WIERSZE1 = tab1.length;
        final int KOLUMNY1 = tab1[0].length;

//        final int WIERSZE2 = tab2.length;
//        final int KOLUMNY2 = tab2[0].length;

        int[][] tabS = new int[WIERSZE1][KOLUMNY1];

        for (int wiersz = 0; wiersz < WIERSZE1; wiersz++) {
            for (int kolumna = 0; kolumna < KOLUMNY1; kolumna++) {
                tabS[wiersz][kolumna] = tab1[wiersz][kolumna] + tab2[wiersz][kolumna];
            }
        }
        for (int wiersz = 0; wiersz < WIERSZE1; wiersz++) {
            for (int kolumna = 0; kolumna < KOLUMNY1; kolumna++) {
                System.out.printf("%d   ", tabS[wiersz][kolumna]);
            }
            System.out.printf("\n");
        }
    }
}