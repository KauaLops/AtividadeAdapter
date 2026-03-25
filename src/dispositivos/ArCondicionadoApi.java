package dispositivos;

public class ArCondicionadoApi {
    public void powerOn(int temperatura) {
        System.out.println("Ar-condicionado ligado a " + temperatura + "°C");
    }

    public void powerOff() {
        System.out.println("Ar-condicionado desligado");
    }

    public void aumentarTemperatura() {
        System.out.println("Temperatura aumentada");
    }

    public void diminuirTemperatura() {
        System.out.println("Temperatura diminuída");
    }
}