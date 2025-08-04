//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Carro carro01 = new Carro("argo","NTU2B84");
        Carro carro02 = new Carro("classic","NTU2B89");
        Carro carro03 = new Carro("onix","NTU2B10");
        System.out.println(carro01.getModelo());
        System.out.println(carro02.getModelo());
        System.out.println(carro03.getModelo());
        carro01.setModelo("pulse");
        System.out.println(carro01.getModelo());
        }
    }
