package principal;

import funcoes.celular.AparelhoTelefonico;
import funcoes.multimidia.ReprodutorMusical;
import funcoes.internet.NavegadorInternet;

public class Iphone implements AparelhoTelefonico, ReprodutorMusical, NavegadorInternet {
    public static void main(String[] args) {
        Iphone iphone = new Iphone();

        iphone.ligar("123456789");
        iphone.atender();
        iphone.iniciarCorreioVoz();

        iphone.tocar();
        iphone.pausar();
        iphone.selecionarMusica("Shape of You");

        iphone.exibirPagina("https://www.facebook.com");
        iphone.adicionarNovaAba();
        iphone.atualizarPagina();
    }

    @Override
    public void ligar(String numero) {
        System.out.println("Ligando para: " + numero);
    }

    @Override
    public void atender() {
        System.out.println("Atendendo ligação");
    }

    @Override
    public void iniciarCorreioVoz() {
        System.out.println("Iniciando correio de voz");
    }

    @Override
    public void selecionarMusica(String musica) {
        System.out.println("Selecionando música: " + musica);
    }

    @Override
    public void tocar() {
        System.out.println("Tocando música");
    }

    @Override
    public void pausar() {
        System.out.println("Pausando música");
    }

    @Override
    public void exibirPagina(String url) {
        System.out.println("Exibindo a página da web: " + url);
    }

    @Override
    public void adicionarNovaAba() {
        System.out.println("Adicionando nova aba");
    }

    @Override
    public void atualizarPagina() {
        System.out.println("Atualizando a página");
    }
}
