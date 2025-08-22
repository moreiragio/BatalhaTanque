package roboTanque;

import java.sql.SQLOutput;

public class RoboTanque implements Canhao, Posicao, Cor{

    private int x,y;
    private CoresRGB corTanque, corCanhao;

    public RoboTanque(int x, int y, CoresRGB corTanque, CoresRGB corCanhao) {
        this.x = x;
        this.y = y;
        this.corTanque = corTanque;
        this.corCanhao = corCanhao;
    }

    @Override
    public void atirar(long cadencia) {
        for (int i=1; i<=5; i++) {
            System.out.println("Atirando...");
        }
    }

    @Override
    public void atirar() {
        for (int i=1; i<=5; i++) {
            System.out.println("Atirando...");
        }
    }

    @Override
    public void atribCorTanque(CoresRGB corTanque) {
        this.corTanque=corTanque;
    }

    @Override
    public void atribCorCanhao(CoresRGB corCanhao) {
        this.corCanhao=corCanhao;
    }

    @Override
    public CoresRGB retCorTanque() {
        return corTanque;
    }

    @Override
    public CoresRGB retCorCanhao() {
        return corCanhao;
    }

    @Override
    public void movLeste() {
        x++;

    }

    @Override
    public void movOeste() {
        x--;
    }

    @Override
    public void movSul() {
        y++;
    }

    @Override
    public void movNorte() {
        y--;
    }

    @Override
    public String toString() {
        return "RoboTanque{" +
                "x=" + x +
                ", y=" + y +
                ", corTanque=" + corTanque +
                ", corCanhao=" + corCanhao +
                '}';
    }

    @Override
    public int retPosicaoX() {
        return x;
    }

    @Override
    public int retPosicaoY() {
        return y++;
    }
}
