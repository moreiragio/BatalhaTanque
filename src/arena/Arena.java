package arena;
import roboTanque.RoboTanque;
import roboTanque.CoresRGB;

public class Arena {
    public static void main(String[] args) {
        RoboTanque xaropada = new RoboTanque(0,0,CoresRGB.GREEN, CoresRGB.RED);
        xaropada.movNorte();
        xaropada.movNorte();
        xaropada.movLeste();
        xaropada.atirar();
        System.out.println(xaropada);
    }
}
