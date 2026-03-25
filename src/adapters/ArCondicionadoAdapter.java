package adapters;

import controle.ControleUniversal;
import dispositivos.ArCondicionadoApi;

public class ArCondicionadoAdapter implements ControleUniversal {
    private ArCondicionadoApi ar;

    public ArCondicionadoAdapter(ArCondicionadoApi ar) {
        this.ar = ar;
    }

    @Override
    public void ligar() {
        ar.powerOn(24); // temperatura padrão
    }

    @Override
    public void desligar() {
        ar.powerOff();
    }

    @Override
    public void aumentarVolume() {
        ar.aumentarTemperatura();
    }

    @Override
    public void diminuirVolume() {
        ar.diminuirTemperatura();
    }
}