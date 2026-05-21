import java.util.Scanner;

public class Duelo {

    public static void main(String[] args){
//inicializar valores de vida
        int vidaVoldemort = 100;
        int vidaMago = 100;
//se pide el nombre del usuario y el valor máximo
        Scanner lector = new Scanner(System.in);
        System.out.println("Bienvenido al Super Duelo contra el que no debe ser nombrado");
        System.out.println("Ingrese el nombre de su personaje, joven mago: ");
        String nombre = lector.nextLine();
        System.out.println("Perfecto, joven " +nombre+ ", defina el valor máximo de su ataque: ");
        int limite = lector.nextInt();
//se invoca el módulo y calcula el daño generado
        int ataque = calcularAtaque(limite);
        vidaVoldemort = vidaVoldemort - ataque;
//se imprime el daño
        System.out.println("Su ataque fue de " +ataque+ ", la vida de Voldemort ahora es " +vidaVoldemort);
    }
//módulo que calcula aleatoriamente el ataque
    public static int calcularAtaque(int limite) {
        int numAlea = (int)(Math.random() * limite ) + 1;
        return numAlea;
    }
    
}
