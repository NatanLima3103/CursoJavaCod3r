package br.com.cod3r.cm.visao;

import br.com.cod3r.cm.excecao.ExplosaoException;
import br.com.cod3r.cm.excecao.SairException;
import br.com.cod3r.cm.modelo.Tabuleiro;

import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class TabuleiroConsole {

    private Tabuleiro tabuleiro;
    private Scanner entrada = new Scanner(System.in);

    public TabuleiroConsole(Tabuleiro tabuleiro) {
        this.tabuleiro = tabuleiro;

        executarJogo();
    }

    private void executarJogo() {
        try {
            boolean continuar = true;

            while (continuar) {
                cicloDoJogo();

                String resposta = capturarValorDigitado("Outra partida? (s/n) ");

                if ("n".equalsIgnoreCase(resposta)) {
                    continuar = false;
                } else {
                    tabuleiro.reiniciar();
                }
            }
        } catch (SairException e) {
            System.out.println("Tchau!!!");
        } finally {
            entrada.close();
        }
    }

    private void cicloDoJogo() {
        try {

            while (!tabuleiro.objetivoAlcancado()) {

                try {
                    System.out.println(tabuleiro);

                    String digitado = capturarValorDigitado("Digite (x, y): ");

                    Iterator<Integer> xy = Arrays.stream(digitado.split(","))
                            .map(e -> Integer.parseInt(e.trim()))
                            .iterator();

                    digitado = capturarValorDigitado("1 - Abrir ou 2 - (Des)Marcar: ");

                    if ("1".equals(digitado)) {
                        tabuleiro.abrir(xy.next(), xy.next());
                    } else if ("2".equals(digitado)) {
                        tabuleiro.alterarMarcacao(xy.next(), xy.next());
                    } else {
                        System.out.println("Opção inválida! Escolha 1 ou 2.");
                    }
                } catch (NumberFormatException | NoSuchElementException e){
                    System.out.println("Valor inválido! Use o formato x, y com números. Ex: 3, 3");
                }
            }

            System.out.println(tabuleiro);
            System.out.println("Você ganhou!!!");
        } catch (ExplosaoException e) {
            System.out.println(tabuleiro);
            System.out.println("Você perdeu!");
        }
    }

    private String capturarValorDigitado(String texto) {
        System.out.print(texto);

        if (!entrada.hasNextLine()) {
            throw new SairException();
        }

        String digitado = entrada.nextLine();

        if ("Sair".equalsIgnoreCase(digitado)) {
            throw new SairException();
        }

        return digitado;
    }
}
