package com.mycompany.loops_game;
import java.util.*;

public class Loops_Game {

    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rc = new Random();
        int CompGn = rc.nextInt(100) + 1;
        System.out.println("Guess a Number:");
        int UserGn;

        do {
            UserGn = sc.nextInt();
            if (UserGn == CompGn) {
                System.out.println("Congratulations! You Won.");
                break;
            } else if (UserGn > CompGn) {
                System.out.println("High Value!");
            } else {
                System.out.println("Low Value!");
            }
        } while (true);
    }
}
