package jogodavelha;

import java.util.Scanner;
import java.util.Random;

public class Main {

    public static void imprimirJogo(char[] matriz1, char[] matriz2, char[] matriz3){
        System.out.println(" " + matriz1[0] + " | "+ matriz1[1] + " | " + matriz1[2] + " " );
        System.out.println("----------");
        System.out.println(" " + matriz2[0] + " | " + matriz2[1] + " | " + matriz2[2] + " ");
        System.out.println("----------");
        System.out.println(" " + matriz3[0] + " | " + matriz3[1] + " | " + matriz3[2] + " ");
    }

    public static int bloquear(char[] matriz1, char[] matriz2, char[] matriz3){
        char[] tabuleiro = new char[9];
        for (int i = 0; i < 3; i++){
            tabuleiro[i] = matriz1[i];
            tabuleiro[i + 3] = matriz2[i];
            tabuleiro[i + 6] = matriz3[i];
        }

        int[][] linhas = {
            {0,1,2}, {3,4,5}, {6,7,8},
            {0,3,6}, {1,4,7}, {2,5,8},
            {0,4,8}, {2,4,6}
        };

        for (int[] linha : linhas){
            int countO = 0;
            int vazio = -1;
            for (int pos : linha){
                if (tabuleiro[pos] == 'O'){
                    countO++;
                } else if (tabuleiro[pos] == ' '){
                    vazio = pos;
                }
            }
            if (countO == 2 && vazio != -1){
                return vazio;
            }
        }
        return -1;
    }

    public static void main(String[]args){

        Scanner sc = new Scanner(System.in);
        int cont1 = 0;
        int cont2 = 0;
        int cont3 = 0;
        char resultado = ' ';

        char [] matriz1 = {' ', ' ', ' '};
        char [] matriz2 = {' ', ' ', ' '};
        char [] matriz3 = {' ', ' ', ' '};

        System.out.println("BEM VINDO AO NOSSO JOGO DA VELHA!");
        System.out.println("As posições do tabuleiro são: ");
        System.out.println(" 1 | 2 | 3 ");
        System.out.println("-------------");
        System.out.println(" 4 | 5 | 6 ");
        System.out.println("-------------");
        System.out.println(" 7 | 8 | 9 ");

        while (resultado != 'v' && resultado != 'd' && resultado != 'e') {
            char foi = 'N';
            System.out.println("Digite a posição que deseja inserir o valor: ");

            if (!sc.hasNextInt()){
                System.out.println("Inválido. Digite um número inteiro de 1 a 9.");
                sc.next();
                continue;
            }

            int posicao = sc.nextInt();

            posicao -= 1;
        
            if (posicao >=0 && posicao <3){
                if (matriz1[posicao] != 'O' && matriz1[posicao] != 'X'){
                    matriz1[posicao] = 'O';
                    cont1 += 1;
                }
                else{
                    System.out.println("Posição já preenchida! Escolha outra.");
                    continue;
                }
            }

            else if (posicao >=3 && posicao <6){
                if (matriz2[posicao - 3] != 'O' && matriz2[posicao - 3] != 'X'){
                    matriz2[posicao - 3] = 'O';
                    cont2 += 1;
                }
                else{
                    System.out.println("Posição já preenchida! Escolha outra.");
                    continue;
                }
            }

            else if (posicao >=6 && posicao <9){
                if (matriz3[posicao - 6] != 'O' && matriz3[posicao - 6] != 'X'){
                    matriz3[posicao - 6] = 'O';
                    cont3 += 1;
                }
                else{
                    System.out.println("Posição já preenchida! Escolha outra.");
                    continue;
                }
            }
            else {
                System.out.println("Valor inválido, digite um novo!");
                continue;
            }

            if (matriz1[0] == 'O' && matriz1[1] == 'O' && matriz1[2] == 'O') {
                resultado = 'v';
                imprimirJogo(matriz1, matriz2, matriz3);
                break;
            }

            else if (matriz2[0] == 'O' && matriz2[1] == 'O' && matriz2[2] == 'O') {
                resultado = 'v';
                imprimirJogo(matriz1, matriz2, matriz3);
                break;
            }

            else if (matriz3[0] == 'O' && matriz3[1] == 'O' && matriz3[2] == 'O') {
                resultado = 'v';
                imprimirJogo(matriz1, matriz2, matriz3);
                break;
            }

            else if (matriz1[0] == 'O' && matriz2[0] == 'O' && matriz3[0] == 'O') {
                resultado = 'v';
                imprimirJogo(matriz1, matriz2, matriz3);
                break;
            }

            else if (matriz1[1] == 'O' && matriz2[1] == 'O' && matriz3[1] == 'O') {
                resultado = 'v';
                imprimirJogo(matriz1, matriz2, matriz3);
                break;
            }

            else if (matriz1[2] == 'O' && matriz2[2] == 'O' && matriz3[2] == 'O') {
                resultado = 'v';
                imprimirJogo(matriz1, matriz2, matriz3);
                break;
            }

            else if (matriz1[0] == 'O' && matriz2[1] == 'O' && matriz3[2] == 'O') {
                resultado = 'v';
                imprimirJogo(matriz1, matriz2, matriz3);
                break;
            }

            else if (matriz3[0] == 'O' && matriz2[1] == 'O' && matriz1[2] == 'O') {
                resultado = 'v';
                imprimirJogo(matriz1, matriz2, matriz3);
                break;
            }

            while (foi == 'N'){
                Random random = new Random();

                int bloqueio = bloquear(matriz1, matriz2, matriz3);
                if (bloqueio != -1){
                    posicao = bloqueio;
                } else {
                    posicao = random.nextInt(9);
                }

                if (posicao >=0 && posicao <3 && cont1 < 3){
                    while (matriz1[posicao] == 'O' || matriz1[posicao] == 'X'){
                        posicao = random.nextInt(3);
                    }
                    if (matriz1[posicao] != 'O' && matriz1[posicao] != 'X'){
                        matriz1[posicao] = 'X';
                        cont1 += 1;
                        foi = 'S';
                    }
                }
                else if (posicao >=0 && posicao <3 && cont1 == 3){
                    posicao = random.nextInt(3) + 3;
                }

                if (posicao >=3 && posicao <6 && cont2 < 3){
                    while (matriz2[posicao - 3] == 'O' || matriz2[posicao - 3] == 'X'){
                        posicao = random.nextInt(3) + 3;
                    }
                    if (matriz2[posicao - 3] != 'O' && matriz2[posicao - 3] != 'X'){
                        matriz2[posicao - 3] = 'X';
                        cont2 += 1;
                        foi = 'S';
                    }
                }
                else if (posicao >=3 && posicao <6 && cont2 == 3) {
                    posicao = random.nextInt(3) + 6;
                }

                if (posicao >=6 && posicao <9 && cont3 < 3){
                    while (matriz3[posicao - 6] == 'O' || matriz3[posicao - 6] == 'X'){
                        posicao = random.nextInt(3) + 6;
                    }
                    if (matriz3[posicao - 6] != 'O' && matriz3[posicao - 6] != 'X'){
                        matriz3[posicao - 6] = 'X';
                        cont3 += 1;
                        foi = 'S';
                    }
                }
                else if (posicao >=6 && posicao <9 && cont3 == 3) {
                    posicao = random.nextInt(3);
                }

                if ((cont1 + cont2 + cont3) == 9 ) {
                    foi = 'S';
                }

                if (matriz1[0] == 'X' && matriz1[1] == 'X' && matriz1[2] == 'X') {
                    resultado = 'd';
                    break;
                }
                else if (matriz2[0] == 'X' && matriz2[1] == 'X' && matriz2[2] == 'X') {
                    resultado = 'd';
                    break;
                }
                else if (matriz3[0] == 'X' && matriz3[1] == 'X' && matriz3[2] == 'X') {
                    resultado = 'd';
                    break;
                }
                else if (matriz1[0] == 'X' && matriz2[0] == 'X' && matriz3[0] == 'X') {
                    resultado = 'd';
                    break;
                }
                else if (matriz1[1] == 'X' && matriz2[1] == 'X' && matriz3[1] == 'X') {
                    resultado = 'd';
                    break;
                }
                else if (matriz1[2] == 'X' && matriz2[2] == 'X' && matriz3[2] == 'X') {
                    resultado = 'd';
                    break;
                }
                else if (matriz1[0] == 'X' && matriz2[1] == 'X' && matriz3[2] == 'X') {
                    resultado = 'd';
                    break;
                }
                else if (matriz3[0] == 'X' && matriz2[1] == 'X' && matriz1[2] == 'X') {
                    resultado = 'd';
                    break;
                }
                else if (cont1 + cont2 + cont3 == 9) {
                    resultado = 'e';
                    break;
                }
            }

            imprimirJogo(matriz1, matriz2, matriz3);
        }

        if (resultado == 'v'){
            System.out.println("Parabéns! Você venceu o jogo");
        }
        else if (resultado =='d'){
            System.out.println("Derrota! Tente novamente");
        }
        else if (resultado == 'e') {
            System.out.println("Empate! Tente novamente");
        }
        sc.close();
    }
}