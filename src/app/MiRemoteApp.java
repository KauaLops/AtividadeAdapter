package app;

import controle.ControleUniversal;

public class MiRemoteApp {

    private ControleUniversal dispositivo;

    public void setDispositivo(ControleUniversal dispositivo) {
        this.dispositivo = dispositivo;
    }

    public void ligarDispositivo() {
        dispositivo.ligar();
    }

    public void desligarDispositivo() {
        dispositivo.desligar();
    }

    public void aumentar() {
        dispositivo.aumentarVolume();
    }

    public void diminuir() {
        dispositivo.diminuirVolume();
    }
}