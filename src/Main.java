import adapters.ArCondicionadoAdapter;
import adapters.LgAdapter;
import adapters.SamsungAdapter;
import app.MiRemoteApp;
import controle.ControleUniversal;
import dispositivos.ArCondicionadoApi;
import dispositivos.TvLgApi;
import dispositivos.TvSamsungApi;

public class Main {
    public static void main(String[] args) {

        MiRemoteApp controle = new MiRemoteApp();

        // TV Samsung
        TvSamsungApi samsung = new TvSamsungApi();
        ControleUniversal samsungAdapter = new SamsungAdapter(samsung);

        controle.setDispositivo(samsungAdapter);
        controle.ligarDispositivo();
        controle.aumentar();
        controle.desligarDispositivo();

        System.out.println("------------------");

        // TV LG
        TvLgApi lg = new TvLgApi();
        ControleUniversal lgAdapter = new LgAdapter(lg);

        controle.setDispositivo(lgAdapter);
        controle.ligarDispositivo();
        controle.aumentar();
        controle.desligarDispositivo();

        System.out.println("------------------");

        // Ar-condicionado
        ArCondicionadoApi ar = new ArCondicionadoApi();
        ControleUniversal arAdapter = new ArCondicionadoAdapter(ar);

        controle.setDispositivo(arAdapter);
        controle.ligarDispositivo();
        controle.aumentar();
        controle.desligarDispositivo();
    }
}